// Пакет доступа к данным скрывает SQL от сервлетов.
package dao;

// List хранит упорядоченную последовательность объектов.
import java.util.List;
// Общий тип ошибок при работе с хранилищем.
import exception.DAOException;

// Параметр T заменяется на Person или Role в конкретном DAO.
public interface RepositoryDAO<T> {
    // Создание возвращает присвоенный базой ключ.
    Long insert(T entity) throws DAOException;
    // Обновление использует ключ внутри объекта.
    void update(T entity) throws DAOException;
    // Для удаления передаём только ключ.
    void delete(Long id) throws DAOException;
    // Поиск возвращает объект или null, если запись отсутствует.
    T findById(Long id) throws DAOException;
    // Выборка возвращает список объектов типа T.
    List<T> findAll() throws DAOException;
}
