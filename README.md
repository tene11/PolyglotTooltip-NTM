# PolyglotTooltip: NTM

**English** | [日本語](#日本語)

An addon that brings [PolyglotTooltip](https://github.com/StarskyXIII/PolyglotTooltip)'s extra-language search
to the search boxes of [NTM Continuum](https://github.com/Warfactory-Official/NTM-Continuum).
Client-side only (not needed on servers).

This is the `modern` branch. Other versions are on other branches:

- `modern`: Minecraft 1.20.1 / 1.21.1 / 26.1.2 (NTM Continuum) — this branch
- `1.12.2`: Minecraft 1.12.2 (HBM's NTM: Community Edition)
- `1.7.10`: Minecraft 1.7.10 (original HBM's Nuclear Tech Mod)

## Supported screens

- Anvil (construction recipe search)
- Recipe selector (every machine that picks a recipe, such as the Assembly Machine and Chemical Plant)
- Ammo Press
- Pneumatic Storage Network - Access Terminal
- Fluid Filter Identifier (fluid selection screen)
- Turret Mob Filter

Machines added by [NTM Continuum Space](https://github.com/Warfactory-Official/NTM-Continuum-Space) use the same recipe selector, so they are supported as well.

## Supported versions

- Minecraft 1.20.1 (Forge / Fabric), 1.21.1 (NeoForge / Fabric), 26.1.2 (NeoForge / Fabric) — the same versions as NTM Continuum
- Required: NTM Continuum, PolyglotTooltip

## Building

Dependencies (NTM Continuum, Golem Core, GemRender, PolyglotTooltip) are downloaded automatically from CurseMaven.

The source is shared by every version with [Stonecutter](https://stonecutter.kikugie.dev/).

1. Run `gradlew chiseledBuild` to build every version (or `gradlew :1.20.1-forge:build` for one)
2. The jars are created in `versions/<version>/build/libs`

To test in a development environment, `gradlew :<version>:runClient` (for example `:1.21.1-neoforge:runClient`) starts the game with all dependencies.
CurseForge file IDs of the dependencies are set per version in `versions/<version>/gradle.properties`.

## License

MIT

---

## 日本語

[PolyglotTooltip](https://github.com/StarskyXIII/PolyglotTooltip) の追加言語での検索を、
[NTM Continuum](https://github.com/Warfactory-Official/NTM-Continuum) の検索欄でも使えるようにするアドオンです。
クライアント専用（サーバーには不要）。

これは `modern` ブランチです。ほかのバージョンは別のブランチにあります。

- `modern`: Minecraft 1.20.1 / 1.21.1 / 26.1.2（NTM Continuum）— このブランチ
- `1.12.2`: Minecraft 1.12.2（HBM's NTM: Community Edition）
- `1.7.10`: Minecraft 1.7.10（本家 HBM's Nuclear Tech Mod）

### 対応している画面

- 加工用金床（建造レシピの検索）
- レシピ選択画面（組立装置、化学プラントなどレシピを選ぶ機械すべて）
- 弾薬作業台
- 空気圧倉庫ネットワーク - アクセスターミナル（Pneumatic Storage Network - Access Terminal）
- 流体識別ツールの液体選択画面
- タレットモブフィルター

[NTM Continuum Space](https://github.com/Warfactory-Official/NTM-Continuum-Space) で追加される機械も、同じレシピ選択画面を使うので対応しています。

### 対応バージョン

- Minecraft 1.20.1（Forge / Fabric）、1.21.1（NeoForge / Fabric）、26.1.2（NeoForge / Fabric）。NTM Continuum と同じ範囲です
- 前提mod：NTM Continuum、PolyglotTooltip

### ビルド方法

依存 mod（NTM Continuum、Golem Core、GemRender、PolyglotTooltip）は CurseMaven から自動で取得します。

ソースは [Stonecutter](https://stonecutter.kikugie.dev/) で全バージョン共通です。

1. `gradlew chiseledBuild` で全バージョンをビルドする（1 つだけなら `gradlew :1.20.1-forge:build` など）
2. `versions/<バージョン>/build/libs` に jar ができる

開発環境で試すときは `gradlew :<バージョン>:runClient`（例: `:1.21.1-neoforge:runClient`）で、依存 mod ごと起動できます。
依存 mod の CurseForge ファイル ID は `versions/<バージョン>/gradle.properties` で指定します。

### ライセンス

MIT
