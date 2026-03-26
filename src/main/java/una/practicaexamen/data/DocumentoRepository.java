package una.practicaexamen.data;
import una.practicaexamen.logic.Documento;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DocumentoRepository extends CrudRepository<Documento,String> {
}
