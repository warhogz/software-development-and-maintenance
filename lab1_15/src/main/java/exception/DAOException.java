// Пакет ошибок приложения.
package exception;

/** Ошибка уровня доступа к данным. */
// Проверяемое исключение нужно обработать или объявить в throws.
public class DAOException extends Exception {
    // Сохраняем исходную причину для диагностики.
    public DAOException(Throwable cause) { super(cause); }
}
