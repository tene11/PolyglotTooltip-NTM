# PolyglotTooltip: NTM (1.7.10)

**English** | [日本語](#日本語)

An addon that brings [PolyglotTooltip](https://github.com/StarskyXIII/PolyglotTooltip)'s extra-language search
to the search boxes of [HBM's Nuclear Tech Mod](https://github.com/HbmMods/Hbm-s-Nuclear-Tech-GIT) (the original 1.7.10 version).
Client-side only (not needed on servers).

This is the `1.7.10` branch. Other versions are on other branches:

- `modern`: Minecraft 1.20.1 / 1.21.1 / 26.1.2 (NTM Continuum)
- `1.12.2`: Minecraft 1.12.2 (NTM Community Edition)
- `1.7.10`: Minecraft 1.7.10 (original HBM's Nuclear Tech Mod) — this branch

## Supported screens

- Anvil (construction recipe search)
- Recipe selector (every machine that picks a recipe, such as the Assembly Machine and Chemical Plant)
- Ammo Press
- Fluid Identifier (fluid selection screen)

## Supported versions

- Minecraft 1.7.10 (Forge 10.13.4.1614)
- Required: HBM's Nuclear Tech Mod, PolyglotTooltip (1.7.10), UniMixins, NotEnoughItems (GTNH version, needed by PolyglotTooltip)

## Building

Built with the [GTNH ExampleMod1.7.10](https://github.com/GTNewHorizons/ExampleMod1.7.10) build script. Java 25 is needed to run Gradle.
Dependencies are downloaded automatically from CurseMaven; their CurseForge file IDs are set in `dependencies.gradle`.

1. Run `gradlew build`
2. The jar is created in `build/libs`

`gradlew runClient` starts the game with all dependencies.

## License

MIT

---

## 日本語

[PolyglotTooltip](https://github.com/StarskyXIII/PolyglotTooltip) の追加言語での検索を、
[HBM's Nuclear Tech Mod](https://github.com/HbmMods/Hbm-s-Nuclear-Tech-GIT)（1.7.10 の本家版）の検索欄でも使えるようにするアドオンです。
クライアント専用（サーバーには不要）。

これは `1.7.10` ブランチです。ほかのバージョンは別のブランチにあります。

- `modern`: Minecraft 1.20.1 / 1.21.1 / 26.1.2（NTM Continuum）
- `1.12.2`: Minecraft 1.12.2（NTM Community Edition）
- `1.7.10`: Minecraft 1.7.10（本家 HBM's Nuclear Tech Mod）— このブランチ

### 対応している画面

- 加工用金床（建造レシピの検索）
- レシピ選択画面（組立装置、化学プラントなどレシピを選ぶ機械すべて）
- 弾薬作業台
- 流体識別ツールの液体選択画面

### 対応バージョン

- Minecraft 1.7.10（Forge 10.13.4.1614）
- 前提mod：HBM's Nuclear Tech Mod、PolyglotTooltip（1.7.10 版）、UniMixins、NotEnoughItems（GTNH 版。PolyglotTooltip が必要とする）

### ビルド方法

[GTNH ExampleMod1.7.10](https://github.com/GTNewHorizons/ExampleMod1.7.10) のビルドスクリプトを使っています。Gradle の実行には Java 25 が必要です。
依存 mod は CurseMaven から自動で取得します。CurseForge のファイル ID は `dependencies.gradle` で指定します。

1. `gradlew build` を実行する
2. `build/libs` に jar ができる

`gradlew runClient` で依存 mod ごと起動できます。

### ライセンス

MIT
