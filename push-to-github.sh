#!/bin/bash

# Space Survival - GitHub 推送脚本
# 使用方法：./push-to-github.sh 你的 GitHub 用户名

if [ -z "$1" ]; then
    echo "❌ 请提供 GitHub 用户名"
    echo "用法：./push-to-github.sh your-username"
    exit 1
fi

USERNAME=$1
REPO_URL="https://github.com/${USERNAME}/space-survival.git"

echo "🚀 开始推送到 GitHub..."
echo "用户名：${USERNAME}"
echo "仓库：${REPO_URL}"
echo ""

# 检查是否已存在 remote
if git remote -v | grep -q origin; then
    echo "📝 更新现有 remote..."
    git remote set-url origin ${REPO_URL}
else
    echo "📝 添加 remote..."
    git remote add origin ${REPO_URL}
fi

echo ""
echo "📤 推送到 GitHub..."
echo "⚠️  需要输入 GitHub 认证信息："
echo "   - Username: 你的 GitHub 用户名"
echo "   - Password: Personal Access Token (不是登录密码)"
echo ""
echo "💡 如果没有 Token，访问：https://github.com/settings/tokens"
echo ""

# 执行推送
git push -u origin main

if [ $? -eq 0 ]; then
    echo ""
    echo "✅ 推送成功！"
    echo ""
    echo "📦 项目地址：https://github.com/${USERNAME}/space-survival"
    echo ""
    echo "🎉 接下来可以："
    echo "   1. 访问项目页面查看"
    echo "   2. 添加项目到简历"
    echo "   3. 分享给朋友"
    echo "   4. 开启 Issues 收集反馈"
else
    echo ""
    echo "❌ 推送失败，请检查："
    echo "   1. GitHub 用户名是否正确"
    echo "   2. 是否已在 GitHub 创建空仓库"
    echo "   3. 认证信息是否正确"
fi
