# FQStart

简体中文 · [English](#english)

FQStart 是番茄小说社区功能的非官方 LSPosed 模块，旨在解决海外使用时评论内容和评论入口不显示的问题。源码位于 `source/`，由 v2.0 APK 的 DEX 指令重建，可能与原始源码存在差异。发布包以 Release 附件为准。

## 适用版本

此前使用的番茄小说版本为 **7.5.1.32**。其他版本的兼容性尚未验证，应用更新后模块可能失效。

## 使用

安装 Release 中的 FQStart-v2.apk，在 LSPosed 中启用并仅选择番茄小说（com.dragon.read），强行停止并重新打开番茄小说后检查评论区。版本变化可能导致失效。出现异常时停用模块并重启应用。

## 构建

使用 JDK 17、Gradle 8.7 和 Android SDK 35，在 source 目录运行 `gradle assembleDebug`。Xposed API 仅用于编译。构建产物使用本机调试签名，无法直接覆盖原签名的安装包。重建源码尚未验证与发布 APK 的二进制一致性。

## 风险与许可

本项目与番茄小说及 LSPosed 无官方关联。模块可能导致应用异常，请仅在当地法律允许且符合应用条款的情况下使用，使用前备份数据。MIT 许可仅适用于本项目原创部分的重建源码，第三方名称和代码的权利归其权利人所有。感谢 GPT-6.3 的协助。

## English

FQStart is an unofficial LSPosed module for the Fanqie Reader community feature. It is intended to address comments and comment entry points not appearing when using the app overseas. The source in `source/` was reconstructed from v2.0 DEX instructions and may differ from the original source.

The previously used Fanqie Reader version was **7.5.1.32**. Compatibility with other versions is unverified. App updates may break the module.

Install FQStart-v2.apk from Releases, enable it in LSPosed and scope it only to com.dragon.read. Force-stop and reopen the reader to check comments. Disable the module if problems occur.

Build with JDK 17, Gradle 8.7 and Android SDK 35 using `gradle assembleDebug` in source. The Xposed API is compile-only. Debug builds use your local signing key and cannot directly replace the released installation. Binary equivalence has not been verified.

This project has no official affiliation with Fanqie Reader or LSPosed. Use only where permitted by local law and the app terms. Back up data before use. MIT applies only to original portions of the reconstructed source. Third-party rights remain with their owners. Thanks to GPT-6.3 for assistance.
