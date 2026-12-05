# PolyglotTooltip: NTM

**English** | [日本語](#日本語)

An addon that brings [PolyglotTooltip](https://github.com/StarskyXIII/PolyglotTooltip)'s extra-language search
to the search boxes of [NTM Continuum](https://github.com/Warfactory-Official/NTM-Continuum).
Client-side only (not needed on servers).

## Supported screens

- Anvil (construction recipe search)
- Recipe selector (every machine that picks a recipe, such as the assembler and chemical plant)
- Ammo press
- Pneumatic Storage Access
- Fluid identifier (fluid selection screen)
- Turret mob filter

Machines added by [NTM Continuum Space](https://github.com/Warfactory-Official/NTM-Continuum-Space) use the same recipe selector, so they are supported as well.

## Supported versions

- Minecraft 1.21.1 / NeoForge (more versions planned)
- Required: NTM Continuum, PolyglotTooltip

## Building

Dependencies (NTM Continuum, Golem Core, GemRender, PolyglotTooltip) are downloaded automatically from CurseMaven.

1. Run `gradlew build`
2. The jar `polyglottooltip_ntm-neoforge-1.21.1-<version>.jar` is created in `build/libs`

To test in a development environment, `gradlew runClient` starts the game with all dependencies.

## License

MIT

---

## 日本語

[PolyglotTooltip](https://github.com/StarskyXIII/PolyglotTooltip) の追加言語での検索を、
[NTM Continuum](https://github.com/Warfactory-Official/NTM-Continuum) の検索欄でも使えるようにするアドオンです。
クライアント専用（サーバーには不要）。

### 対応している画面

- 金床（建造レシピの検索）
- レシピ選択画面（アセンブラー、化学プラントなどレシピを選ぶ機械すべて）
- 弾薬プレス
- 空気圧ストレージ（Pneumatic Storage Access）
- 液体識別子の液体選択画面
- タレットのモブフィルター

[NTM Continuum Space](https://github.com/Warfactory-Official/NTM-Continuum-Space) で追加される機械も、同じレシピ選択画面を使うので対応しています。

### 対応バージョン

- Minecraft 1.21.1 / NeoForge（他バージョンも対応予定）
- 前提mod：NTM Continuum、PolyglotTooltip

### ビルド方法

依存 mod（NTM Continuum、Golem Core、GemRender、PolyglotTooltip）は CurseMaven から自動で取得します。

1. `gradlew build` を実行する
2. `build/libs` に `polyglottooltip_ntm-neoforge-1.21.1-<バージョン>.jar` ができる

開発環境で試すときは `gradlew runClient` で、依存 mod ごと起動できます。

### ライセンス

MIT
