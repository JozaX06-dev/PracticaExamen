package una.practicaexamen.data;
import una.practicaexamen.logic.Tipo;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TipoRepository extends CrudRepository<Tipo,String> {
}
