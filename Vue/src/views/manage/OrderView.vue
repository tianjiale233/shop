<template>
  <div style="padding: 10px">
    <div style="margin: 10px 0;">
      <el-button type="success" round @click="downloadFile">导出</el-button>
      <!--    搜索区域-->
      <el-button type="primary" icon="el-icon-search" style="margin-outside: 10px; float: right" @click="goSearch">搜索</el-button>
      <el-input v-model="search" placeholder="请输入你搜索的订单名称" style="width: 20%; float: right" clearable></el-input>
    </div>

    <!--    表格区域-->
    <el-table
        v-loading="loading"
        :data="tableData"
        stripe border
        style="width: 100%">
      <el-table-column
          prop="id"
          label="订单ID"
          sortable>
      </el-table-column>
      <el-table-column
          prop="orderName"
          label="商品名称">
      </el-table-column>
      <el-table-column
          prop="orderNo"
          label="订单编号" show-overflow-tooltip>
      </el-table-column>
      <el-table-column
          prop="payPrice"
          label="总价">
      </el-table-column>
      <el-table-column
          prop="postFee"
          label="邮费">
      </el-table-column>
      <el-table-column
          prop="createTime" sortable
          label="创建时间" width="150px">
      </el-table-column>
      <el-table-column
          prop="paymentTime" sortable
          label="支付时间" width="150px">
      </el-table-column>
      <el-table-column label="支付状态">
        <!--        这里应该是使用template 和default标签把那个整个data数据取出来，然后scope就是整个数据，每一行数据就是scope.row,tableData=scope-->
        <template #default="scope">
          <span v-if="scope.row.state === 1" style="color: green">已支付</span>
          <span v-if="scope.row.state === 2" style="color: orange">未支付</span>
          <span v-if="scope.row.state === 3" style="color: black">已取消</span>
          <span v-if="scope.row.state === 4" style="color: black">已发货</span>
          <span v-if="scope.row.state === 5" style="color: black">已完成</span>
          <span v-if="scope.row.state === 6" style="color: red">退款中</span>
        </template>
      </el-table-column>
      <el-table-column
          prop="username"
          label="购买人">
      </el-table-column>
      <!--     操作区域-->
      <el-table-column fixed="right" label="操作" align = "center" width="210px">
        <template #default="scope">
          <!--          这里scope.row传入直接是传入一行的数据对象，可以使用row.username取出用户名的-->
          <el-popconfirm title="确定要发货吗？" @confirm="ship(scope.row)" >
            <template #reference>
              <el-button :disabled="scope.row.state !== 1" type="primary" size="mini">发货</el-button>
            </template>
          </el-popconfirm>

          <el-popconfirm title="确定要删除这个商品吗？" @confirm="deleteClick(scope.row.id)" style="margin-left: 10px">
            <template #reference>
            <el-button type="danger" size="mini">删除</el-button>
            </template>
          </el-popconfirm>

          <el-popconfirm title="确定要退款吗？" @confirm="refund(scope.row)" style="margin-left: 10px">
            <template #reference>
          <el-button :disabled="scope.row.state !== 6" type="warning" size="mini">退款</el-button>
            </template>
          </el-popconfirm>

        </template>
      </el-table-column>
    </el-table>

    <!--    页码区域以及弹出表单-->
    <div style="margin: 20px 0">
      <!--    页码区域,在Vue2里面是不支持v-model:prop="data"的，所以我们要用v-bind:prop.sync="data"实现双向绑定-->
      <el-pagination
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
          :current-page.sync="currentPage"
          :page-sizes="[5,10,20]"
          :page-size.sync="pageSize"
          layout="total, sizes, prev, pager, next, jumper"
          :total="totalNumber">
      </el-pagination>
    </div>
  </div>
</template>

<script>
// @ is an alias to /src
import request from "@/utils/request";
import axios from "axios";

export default {
  name: 'OrderView',
  created() {
    document.title = '订单管理';
    this.loadData();
  },
  methods: {
    // 搜索功能
    goSearch:function (){
      this.loadData();
    },
    // 加载表格数据,Get请求，Get请求不能直接传对象，只有Post可以直接传对象进去
    loadData() {
      this.loading = true;
      request.get("/order", {
        params: {
          pageNum: this.currentPage,
          pageSize: this.pageSize,
          search: this.search
        }
      }).then(res => {
        console.log("加载数据的结果"+res);
        this.tableData = res.data.records;
        this.totalNumber = res.data.total;
        this.loading = false;
      })
    },

    deleteClick(id) {
      request.delete('/order/'+id).then(res=>{
        if (res.code === '0') {
          this.$message({
            type: "warning",
            message: "删除成功",
          })
        }else {
          this.$message({
            type: "error",
            message: res.msg,
          })
        }
      });
      // 更新数据
      this.loadData();
    },
    // 表单每页大小的改变，因为有了双向绑定，直接更新一下数据就好了
    handleSizeChange() {
      this.loadData();
    },
    // 改变当前页码
    handleCurrentChange: function () {
      this.loadData();
    },
    downloadFile() {
      axios.get('http://localhost:9876/api/order/download', {
        responseType: 'blob', // 重要：告诉 axios 返回的是二进制数据
      })
          .then(response => {
            // 创建一个临时的 a 标签来触发浏览器下载
            const url = window.URL.createObjectURL(new Blob([response.data]));
            const link = document.createElement('a');
            link.href = url;
            link.setAttribute('download', '订单.xlsx'); // 设置下载的文件名
            document.body.appendChild(link);
            link.click();

            // 清理和释放 URL 对象
            window.URL.revokeObjectURL(url);
            document.body.removeChild(link);
          })
          .catch(error => {
            console.error('文件下载失败:', error);
          });
    },
    refund(row){
      this.$message({
        type: "info",
        message: "马上修改"
      })
      request.put('/refund/time/'+row.orderNo).then(()=>{
        this.loadData();
      });
    },
    ship(row){
      this.$message({
        type: "info",
        message: "马上修改"
      })
      request.put('order/ship/'+ row.orderNo).then(()=>{
        this.loadData();
      });
    }
  },
  data() {
    return {
      // 表示表格正在加载
      loading: true,
      //新建一个表单，用来储存新增商品和修改商品的数据
      form: {},
      // 总数据数
      totalNumber: 400,
      // 当前页码
      currentPage: 1,
      // 一页多少个
      pageSize: 10,
      // 输入框的数据
      search: '',
      // 表格的数据
      tableData: []
    }
  }
}
</script>
<style scoped>
</style>
