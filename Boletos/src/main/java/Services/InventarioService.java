
package Services;

import Models.InventarioModel;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.classic.methods.HttpPost;
import org.apache.hc.client5.http.classic.methods.HttpDelete;
import org.apache.hc.client5.http.classic.methods.HttpPut;
import org.apache.hc.client5.http.entity.EntityBuilder; 
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient; 
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.ClassicHttpResponse; 
import org.apache.hc.core5.http.ContentType;

import java.io.InputStream;
import java.util.List;

public class InventarioService {
    private static final String BASE_URL = "https://apiproyectoii.onrender.com/api/inventario"; 
    private static final ObjectMapper mapper = new ObjectMapper(); 

    public List<InventarioModel> getInventario() throws Exception { 
        try (CloseableHttpClient inventario = HttpClients.createDefault()) {
            HttpGet request = new HttpGet(BASE_URL+"/read"); 
            ClassicHttpResponse response = (ClassicHttpResponse) inventario.execute(request); 
            InputStream is = response.getEntity().getContent();
            return mapper.readValue(is, new TypeReference<List<InventarioModel>>() {});
        }
    }
    
    public InventarioModel getInventarioById(int id) throws Exception { 
        try (CloseableHttpClient inventario = HttpClients.createDefault()) {
            HttpGet request = new HttpGet(BASE_URL + "/read?id_venta=" + id); 
            ClassicHttpResponse response = (ClassicHttpResponse) inventario.execute(request); 
            InputStream is = response.getEntity().getContent();

            // Leer un solo objeto PartidoModel
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(is, InventarioModel.class);
        }
    }
    
    public InventarioModel createInventario(InventarioModel c) throws Exception {
        try (CloseableHttpClient inventario = HttpClients.createDefault()) {
            HttpPost request = new HttpPost(BASE_URL + "/create");
            String json = mapper.writeValueAsString(c); 
            
            System.out.println(json);

            request.setEntity(EntityBuilder.create()
                    .setText(json)
                    .setContentType(ContentType.APPLICATION_JSON) 
                    .build());

            ClassicHttpResponse response = (ClassicHttpResponse) inventario.execute(request);
            InputStream is = response.getEntity().getContent();
            return mapper.readValue(is, InventarioModel.class);
        }
    }
    
    public InventarioModel updateInventario(int id, InventarioModel c) throws Exception {
        try (CloseableHttpClient inventario = HttpClients.createDefault()){
            HttpPut request = new HttpPut(BASE_URL+"/update/"+id);
            String json = mapper.writeValueAsString(c);
                        System.out.println(json);
            
            request.setEntity(EntityBuilder.create()
                    .setText(json)
                    .setContentType(ContentType.APPLICATION_JSON)
                    .build());
            ClassicHttpResponse response = (ClassicHttpResponse) inventario.execute(request);
            InputStream is = response.getEntity().getContent();
            return mapper.readValue(is, InventarioModel.class);
        }
    }        
}
