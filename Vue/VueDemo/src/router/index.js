
import { createRouter, createWebHistory } from 'vue-router';
import StudentLogin from '../views/StudentLogin.vue';
import HelloWorld from '../views/HelloWorld.vue';

const routes = [
  {
    path: '/',
    name: 'Login',
    component: StudentLogin
  },
  {
    path: '/helloworld',
    alias: '/HelloWorldNew',
    name: 'HelloWorld',
    component: HelloWorld
  },
  {
    path: '/faculty',
    name: 'Faculty',
    component: () => import('../views/FacultyView.vue')
  }
];

const router = createRouter({
  history: createWebHistory(),
  routes
});

export default router;
