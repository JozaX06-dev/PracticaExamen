package una.practicaexamen.data;
import una.practicaexamen.logic.Linea;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LineaRepository extends CrudRepository<Linea,Integer> {
}
