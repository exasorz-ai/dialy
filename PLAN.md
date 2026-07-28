# プラン: フェーズ 1 - プロジェクト基盤構築と共通機能

## 1. 目的
`dialy` プロジェクトをゼロから開始するための基盤を構築します。レイヤードアーキテクチャに基づいたディレクトリ構造を整備し、依存関係を定義することで、以降の機能開発を厳格なTDD（テスト駆動開発）フローで進められる状態にします。

## 2. 実装アプローチ

### ① プロジェクト構造の初期化
標準的なMaven/Spring Bootのディレクトリ構造を作成し、以下のパッケージを構成します。
- `com.example.dialy`（ルート）
- `config`（設定類）
- `controller`（リクエスト受付）
- `service`（ビジネスロジック）
- `repository`（DBアクセス）
- `entity`（DBエンティティ）
- `dto`（データ転送オブジェクト）
- `exception`（例外処理）
- リソース配下に `/static`（Bootstrap用）および `/templates`（Thymeleaf用）を作成します。

### ② 依存関係の定義 (`pom.xml`)
Java 21 および Spring Boot 4.1 をベースに、以下の依存関係を追加します。
- `spring-boot-starter-web`, `spring-boot-starter-data-jpa`, `spring-boot-starter-thymeleaf`, `spring-boot-starter-security`, `spring-boot-starter-validation`
- `h2` (ランタイム), `lombok`
- `spring-boot-starter-test`, `spring-security-test` (テスト用)

### ③ 基本アプリケーション設定
- **メインクラス**: アプリケーションのエントリポイントとなる `DialyApplication.java` を作成します。
- **設定ファイル**: `application.properties` を作成し、H2インメモリデータベース (`jdbc:h2:mem:dialydb`) の設定およびH2コンソールの有効化を行います。

### ④ 共通エラーハンドリングの実装
一貫したエラーレスポンスを返すため、以下の仕組みを導入します。
- **`ErrorResponse.java`**: エラー情報を標準化するDTO（タイムスタンプ、ステータス、エラー内容、メッセージ）。
- **`GlobalExceptionHandler.java`**: `@ControllerAdvice` を用い、汎用的な `Exception` やバリデーションエラー (`MethodArgumentNotValidException`) などを一括して捕捉します。
- **言語**: すべてのエラーメッセージおよび内部コメントは**日本語**で記述します。

## 3. 影響範囲（主要ファイル）
- `pom.xml`
- `src/main/java/com/example/dialy/DialyApplication.java`
- `src/main/java/com/example/dialy/exception/GlobalExceptionHandler.java`
- `src/main/java/com/example/dialy/exception/ErrorResponse.java`
- `src/main/resources/application.properties`

## 4. 検証計画
1. **ビルド確認**: `mvn clean compile` を実行し、依存関係が正しく解決されビルドが成功することを確認します。
2. **起動確認**: アプリケーションを起動し、ポート8080で正常に立ち上がり、H2コンソールにアクセスできることを確認します。
3. **例外ハンドラのテスト**: 
    - 意図的に例外をスローするテスト用コントローラーを一時的に作成します。
    - `MockMvc` を使用したJUnitテストにより、`GlobalExceptionHandler` が適切に捕捉し、期待通りの日本語エラーレスポンスを返すことを検証します。
4. **TDD準備完了確認**: `mvn test` がエラーなく実行可能であることを確認します。
