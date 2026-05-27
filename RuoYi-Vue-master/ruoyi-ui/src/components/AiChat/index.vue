<template>
  <div class="ai-chat-container">
    <!-- 悬浮按钮 -->
    <div class="chat-button" @click="toggleChat">
      <i class="el-icon-chat-dot-round"></i>
      <span class="button-text">AI 客服</span>
    </div>

    <!-- 聊天窗口 -->
    <div v-show="visible" class="chat-window">
      <!-- 窗口头部 -->
      <div class="chat-header">
        <div class="header-left">
          <i class="el-icon-service"></i>
          <span>AI 智能客服</span>
        </div>
        <i class="el-icon-close" @click="closeChat"></i>
      </div>

      <!-- 消息列表 -->
      <div class="chat-messages" ref="messageContainer">
        <!-- 欢迎消息 -->
        <div class="message ai-message" v-if="messages.length === 0">
          <div class="avatar">
            <i class="el-icon-service"></i>
          </div>
          <div class="content">
            您好！我是游易网 AI 客服小易，有什么可以帮您的吗？
          </div>
        </div>

        <!-- 历史消息 -->
        <div
          v-for="(msg, index) in messages"
          :key="index"
          :class="['message', msg.type === 'user' ? 'user-message' : 'ai-message']"
        >
          <div v-if="msg.type === 'ai'" class="avatar">
            <i class="el-icon-service"></i>
          </div>
          <div class="content">{{ msg.content }}</div>
          <div v-if="msg.type === 'user'" class="avatar user-avatar">
            <i class="el-icon-user"></i>
          </div>
        </div>

        <!-- 加载状态 -->
        <div v-if="loading" class="message ai-message">
          <div class="avatar">
            <i class="el-icon-service"></i>
          </div>
          <div class="content">
            <i class="el-icon-loading"></i> 正在思考...
          </div>
        </div>
      </div>

      <!-- 输入区域 -->
      <div class="chat-input">
        <el-input
          v-model="inputMessage"
          type="textarea"
          :rows="2"
          placeholder="请输入您的问题..."
          @keyup.enter.native="sendMessage"
          :disabled="loading"
        ></el-input>
        <el-button
          type="primary"
          size="small"
          @click="sendMessage"
          :loading="loading"
          :disabled="!inputMessage.trim()"
        >
          发送
        </el-button>
      </div>
    </div>
  </div>
</template>

<script>
import { sendAiMessage } from '@/api/game/aiChat';

export default {
  name: 'AiChat',
  data() {
    return {
      visible: false,
      loading: false,
      inputMessage: '',
      messages: []
    };
  },
  methods: {
    toggleChat() {
      this.visible = !this.visible;
      if (this.visible) {
        this.$nextTick(() => {
          this.scrollToBottom();
        });
      }
    },
    closeChat() {
      this.visible = false;
    },
    async sendMessage() {
      if (!this.inputMessage.trim() || this.loading) return;

      const userMessage = this.inputMessage.trim();
      this.inputMessage = '';

      this.messages.push({
        type: 'user',
        content: userMessage
      });

      this.scrollToBottom();

      this.loading = true;
      try {
        const response = await sendAiMessage(userMessage);
        console.log('AI 回复:', response);

        if (response.code === 200) {
          this.messages.push({
            type: 'ai',
            content: response.msg || response.data
          });
        } else {
          this.messages.push({
            type: 'ai',
            content: '抱歉，AI 服务返回异常：' + (response.msg || '未知错误')
          });
        }
      } catch (error) {
        console.error('AI 请求失败:', error);
        this.messages.push({
          type: 'ai',
          content: '抱歉，服务暂时不可用，请稍后再试。'
        });
      } finally {
        this.loading = false;
        this.scrollToBottom();
      }
    },
    scrollToBottom() {
      this.$nextTick(() => {
        const container = this.$refs.messageContainer;
        if (container) {
          container.scrollTop = container.scrollHeight;
        }
      });
    }
  }
};
</script>

<style scoped>
.ai-chat-container {
  position: fixed;
  bottom: 80px;
  right: 30px;
  z-index: 9999;
}

.chat-button {
  width: 60px;
  height: 60px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  border-radius: 50%;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  box-shadow: 0 4px 12px rgba(102, 126, 234, 0.4);
  transition: all 0.3s;
}

.chat-button:hover {
  transform: scale(1.1);
  box-shadow: 0 6px 16px rgba(102, 126, 234, 0.6);
}

.chat-button i {
  font-size: 24px;
  color: white;
}

.button-text {
  font-size: 12px;
  color: white;
  margin-top: 2px;
}

.chat-window {
  position: absolute;
  bottom: 70px;
  right: 0;
  width: 380px;
  height: 500px;
  background: white;
  border-radius: 12px;
  box-shadow: 0 8px 24px rgba(0, 0, 0, 0.15);
  display: flex;
  flex-direction: column;
  overflow: hidden;
}

.chat-header {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  padding: 15px 20px;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.header-left {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 16px;
  font-weight: bold;
}

.header-left i {
  font-size: 20px;
}

.chat-header .el-icon-close {
  cursor: pointer;
  font-size: 20px;
}

.chat-messages {
  flex: 1;
  overflow-y: auto;
  padding: 20px;
  background: #f5f7fa;
}

.message {
  display: flex;
  align-items: flex-start;
  margin-bottom: 15px;
  gap: 10px;
}

.avatar {
  width: 36px;
  height: 36px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
  font-size: 18px;
  flex-shrink: 0;
}

.user-avatar {
  background: #409EFF;
}

.content {
  background: white;
  padding: 10px 15px;
  border-radius: 8px;
  max-width: 250px;
  word-wrap: break-word;
  line-height: 1.6;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.05);
}

.user-message {
  flex-direction: row-reverse;
}

.user-message .content {
  background: #409EFF;
  color: white;
}

.chat-input {
  padding: 15px;
  background: white;
  border-top: 1px solid #e4e7ed;
  display: flex;
  gap: 10px;
  align-items: flex-end;
}

.chat-input >>> .el-textarea__inner {
  resize: none;
}
</style>
