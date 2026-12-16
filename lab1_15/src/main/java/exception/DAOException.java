package exception;

/** Ошибка уровня доступа к данным. */
public class DAOException extends Exception {
    public DAOException(Throwable cause) { super(cause); }
}
