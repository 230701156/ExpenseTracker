package com.expensetracker.database;

/**
 * ExpenseDatabase is the main Room database class.
 *
 * It acts as the main access point to the persisted data.
 * We use the Singleton pattern so only ONE instance exists throughout the app.
 *
 * @Database annotation lists all entities (tables) and the database version.
 * Increment version when you change the schema.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\'\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&\u00a8\u0006\u0006"}, d2 = {"Lcom/expensetracker/database/ExpenseDatabase;", "Landroidx/room/RoomDatabase;", "()V", "expenseDao", "Lcom/expensetracker/database/ExpenseDao;", "Companion", "app_debug"})
@androidx.room.Database(entities = {com.expensetracker.model.ExpenseEntity.class}, version = 1, exportSchema = false)
public abstract class ExpenseDatabase extends androidx.room.RoomDatabase {
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private static volatile com.expensetracker.database.ExpenseDatabase INSTANCE;
    @org.jetbrains.annotations.NotNull()
    public static final com.expensetracker.database.ExpenseDatabase.Companion Companion = null;
    
    public ExpenseDatabase() {
        super();
    }
    
    /**
     * Returns the DAO for expense operations.
     */
    @org.jetbrains.annotations.NotNull()
    public abstract com.expensetracker.database.ExpenseDao expenseDao();
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2 = {"Lcom/expensetracker/database/ExpenseDatabase$Companion;", "", "()V", "INSTANCE", "Lcom/expensetracker/database/ExpenseDatabase;", "getDatabase", "context", "Landroid/content/Context;", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        /**
         * Returns the singleton instance of ExpenseDatabase.
         * Creates it if it doesn't exist yet (thread-safe).
         *
         * @param context Application context (use applicationContext to avoid memory leaks)
         */
        @org.jetbrains.annotations.NotNull()
        public final com.expensetracker.database.ExpenseDatabase getDatabase(@org.jetbrains.annotations.NotNull()
        android.content.Context context) {
            return null;
        }
    }
}