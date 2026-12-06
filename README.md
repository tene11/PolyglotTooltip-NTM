# PolyglotTooltip: NTM (1.12.2)

**English** | [日本語](#日本語)

An addon that brings [PolyglotTooltip](https://github.com/StarskyXIII/PolyglotTooltip)'s extra-language search
to the search boxes of [HBM's Nuclear Tech Mod: Community Edition](https://github.com/Warfactory-Official/Hbm-s-Nuclear-Tech-CE).
Client-side only (not needed on servers).

This is the `1.12.2` branch. Other versions are on other branches:

- `modern`: Minecraft 1.20.1 / 1.21.1 / 26.1.2 (NTM Continuum)
- `1.12.2`: Minecraft 1.12.2 (NTM Community Edition) — this branch
- `1.7.10`: Minecraft 1.7.10 (original HBM's Nuclear Tech Mod)

## Supported screens

- Anvil (construction recipe search)
- Recipe selector (every machine that picks a recipe, such as the Assembly Machine and Chemical Plant)
- Ammo Press
- Pneumatic Storage Network - Access Terminal (singleplayer / LAN host only: the search runs on the server side in 1.12.2)
- Fluid Filter Identifier (fluid selection screen)
- Turret Mob Filter

## Supported versions

- Minecraft 1.12.2 (Forge 14.23.5.2847+)
- Required: HBM's NTM: Community Edition, PolyglotTooltip (1.12.2), MixinBooter

## Building

Built with [CleanroomMC TemplateDevEnv](https://github.com/CleanroomMC/TemplateDevEnv) (RetroFuturaGradle). Java 25 is needed to run Gradle.
Dependencies are downloaded automatically from CurseMaven; their CurseForge file IDs are set in `gradle.properties` (`deps_*`).

1. Run `gradlew build`
2. The jar is created in `build/libs`

`gradlew runClient` starts the game with all dependencies. NTM CE is a coremod jar, so it is copied to `run/mods` instead of being put on the classpath.

## License

MIT

---

## 日本語

[PolyglotTooltip](https://github.com/StarskyXIII/PolyglotTooltip) の追加言語での検索を、
[HBM's Nuclear Tech Mod: Community Edition](https://github.com/Warfactory-Official/Hbm-s-Nuclear-Tech-CE) の検索欄でも使えるようにするアドオンです。
クライアント専用（サーバーには不要）。

これは `1.12.2` ブランチです。ほかのバージョンは別のブランチにあります。

- `modern`: Minecraft 1.20.1 / 1.21.1 / 26.1.2（NTM Continuum）
- `1.12.2`: Minecraft 1.12.2（NTM Community Edition）— このブランチ
- `1.7.10`: Minecraft 1.7.10（本家 HBM's Nuclear Tech Mod）

### 対応している画面

- 加工用金床（建造レシピの検索）
- レシピ選択画面（組立装置、化学プラントなどレシピを選ぶ機械すべて）
- 弾薬作業台
- 空気圧倉庫ネットワーク - アクセスターミナル（シングルプレイ / LAN のホストのみ。1.12.2 では検索がサーバー側で行われるため）
- 流体識別ツールの液体選択画面
- タレットモブフィルター

### 対応バージョン

- Minecraft 1.12.2（Forge 14.23.5.2847 以降）
- 前提mod：HBM's NTM: Community Edition、PolyglotTooltip（1.12.2 版）、MixinBooter

### ビルド方法

[CleanroomMC TemplateDevEnv](https://github.com/CleanroomMC/TemplateDevEnv)（RetroFuturaGradle）を使っています。Gradle の実行には Java 25 が必要です。
依存 mod は CurseMaven から自動で取得します。CurseForge のファイル ID は `gradle.properties` の `deps_*` で指定します。

1. `gradlew build` を実行する
2. `build/libs` に jar ができる

`gradlew runClient` で依存 mod ごと起動できます。NTM CE はコアmod の jar なので、クラスパスではなく `run/mods` にコピーして読み込ませます。

### ライセンス

MIT
