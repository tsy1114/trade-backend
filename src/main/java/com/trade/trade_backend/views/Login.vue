<template>
  <div class="login-container">
    <el-form :model="form" @submit.prevent="handleLogin">
      <h2>校园二手交易平台</h2>
      <el-form-item label="用户名">
        <el-input v-model="form.username" placeholder="请输入用户名" />
      </el-form-item>
      <el-form-item label="密码">
        <el-input v-model="form.password" type="password" placeholder="请输入密码" />
      </el-form-item>
      <el-button type="primary" native-type="submit" :loading="loading">
        {{ loading ? '登录中...' : '登录' }}
      </el-button>
      <el-button @click="goToRegister">注册</el-button>
    </el-form>
  </div>
</template>

<script setup>
import { ref } from 'vue';
import { useRouter } from 'vue-router';
import { ElMessage } from 'element-plus';
import request from '@/utils/request';

const router = useRouter();
const loading = ref(false);
const form = ref({ username: '', password: '' });

const handleLogin = async () => {
  loading.value = true;
  try {
    const res = await request.post('/auth/login', form.value);
    if (res.code === 200) {
      localStorage.setItem('token', res.data);
      ElMessage.success('登录成功');
      router.push('/');
    } else {
      ElMessage.error(res.message);
    }
  } catch (error) {
    ElMessage.error('登录失败');
  } finally {
    loading.value = false;
  }
};

const goToRegister = () => router.push('/register');
</script>