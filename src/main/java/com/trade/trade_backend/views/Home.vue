<template>
  <div>
    <el-input v-model="keyword" placeholder="搜索商品" @input="searchGoods" />
    <el-table :data="goodsList" style="width: 100%">
      <el-table-column prop="title" label="商品名称" />
      <el-table-column prop="price" label="价格" />
      <el-table-column prop="category" label="分类" />
      <el-table-column label="操作">
        <template #default="{ row }">
          <el-button size="small" @click="viewDetail(row.id)">查看</el-button>
          <el-button size="small" type="primary" @click="favorite(row.id)">收藏</el-button>
        </template>
      </el-table-column>
    </el-table>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import { useRouter } from 'vue-router';  // ← 导入 router
import { ElMessage } from 'element-plus';  // ← 导入 ElMessage
import request from '@/utils/request';

const router = useRouter();  // ← 创建 router 实例
const goodsList = ref([]);
const keyword = ref('');

const loadGoods = async () => {
  try {
    const res = await request.get('/goods/hot');  // ← 改成 /hot
    if (res.code === 200) {
      goodsList.value = res.data;
    }
  } catch (error) {
    ElMessage.error('加载商品失败');
  }
};

const searchGoods = async () => {
  if (!keyword.value.trim()) {
    loadGoods();
    return;
  }
  try {
    const res = await request.get('/goods/search', {
      params: { keyword: keyword.value }
    });
    if (res.code === 200) {
      goodsList.value = res.data;
    }
  } catch (error) {
    ElMessage.error('搜索失败');
  }
};

const viewDetail = (id) => {
  router.push(`/goods/${id}`);
};

const favorite = async (id) => {
  console.log('点击收藏，商品ID:', id);

  const token = localStorage.getItem('token');
  if (!token) {
    ElMessage.warning('请先登录');
    router.push('/login');
    return;
  }

  try {
    const res = await request.post('/favorite/add', { goodsId: id });
    console.log('收藏返回:', res);
    if (res.code === 200) {
      ElMessage.success('收藏成功 ❤️');
    } else {
      ElMessage.error(res.message || '收藏失败');
    }
  } catch (error) {
    console.error('收藏错误:', error);
    ElMessage.error('收藏失败，请查看控制台');
  }
};

onMounted(loadGoods);
</script>