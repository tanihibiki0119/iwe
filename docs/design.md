# IWE（Integrated Workout Environment）基本設計

## 1. データ設計

### 1.1. ER図

```mermaid
erDiagram
    
    menus ||--o{ sessions : "含む"
    users ||--o{ sessions : "ユーザがセッションを持つ"
    sessions ||--o{ sets : "含む"
    exercises ||--o{ sets : "種目の実施記録"
    users ||--o{ menus : "ユーザがメニューを持つ"
    menus ||--o{ menu_items : "メニューの具体"
    exercises ||--o{ menu_items:  "エクササイズの具体"
    
    users {
        int user_id PK
        string user_name
        timestamp created_at
        timestamp deleted_at
    }
    
    sessions {
        int session_id PK
        int menu_id FK
        int user_id FK
        date session_day
    }

    sets {
        int set_id PK
        int session_id FK
        int exercise_id FK
        float weight "NULL可"
        int reps "NULL可"
        int set_number
        int seconds "NULL可"
    }

    exercises {
        int exercise_id PK
        string exercise_name
        string body_part
    }

    menus{
        int user_id FK
        int menu_id PK
        string menu_name
    }
    
    menu_items{
        int menu_id FK
        int menu_item_id PK
        int exercise_id FK
        int target_reps "NULL可"
        float target_weight "NULL可"
        int target_sets
        int target_rir "NULL可"
        int target_seconds "NULL可"
    }
```

### 1.2. 各テーブルの説明

- **users**: ユーザの情報を管理。ID、ユーザ名、アカウントの作成日と、アカウントの削除日
- **menus**: 各ユーザが登録する、一連の筋トレのセット。「上半身Day」などで管理
- **menu_items**:各メニューの具体的な情報。どの種目を、どの回数・重量・RIR・秒数やるのか記録。
- **sessions**: 各ユーザが実際に行ったメニューと日にち
- **sets**: 各セッションで行った種目と、その実際の回数・重量・RIR・秒数
- **exercises**: 筋トレの種目のDB

### 1.3. ルール

- menu_itemsについて、reps・rir・secondsのどれか1つは必ず入る