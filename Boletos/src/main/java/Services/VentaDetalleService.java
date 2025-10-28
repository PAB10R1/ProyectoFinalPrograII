
package Services;

import Models.VentaDetalleModel;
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

public class VentaDetalleService {
    private static final String BASE_URL = "https://apiproyectoii.onrender.com/api/detalle"; 
    private static final ObjectMapper mapper = new ObjectMapper(); 

    public List<VentaDetalleModel> getDetalle() throws Exception { 
        try (CloseableHttpClient venta = HttpClients.createDefault()) {
            HttpGet request = new HttpGet(BASE_URL+"/read"); 
            ClassicHttpResponse response = (ClassicHttpResponse) venta.execute(request); 
            InputStream is = response.getEntity().getContent();
            return mapper.readValue(is, new TypeReference<List<VentaDetalleModel>>() {});
        }
    }
    
    public VentaDetalleModel getDetalleById(int id) throws Exception { 
        try (CloseableHttpClient venta = HttpClients.createDefault()) {
            HttpGet request = new HttpGet(BASE_URL + "/read?id_detalle=" + id); 
            ClassicHttpResponse response = (ClassicHttpResponse) venta.execute(request); 
            InputStream is = response.getEntity().getContent();

            // Leer un solo objeto PartidoModel
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(is, VentaDetalleModel.class);
        }
    }
    
    public VentaDetalleModel createDetalle(VentaDetalleModel c) throws Exception {
        try (CloseableHttpClient venta = HttpClients.createDefault()) {
            HttpPost request = new HttpPost(BASE_URL + "/create");
            String json = mapper.writeValueAsString(c); 
            


            request.setEntity(EntityBuilder.create()
                    .setText(json)
                    .setContentType(ContentType.APPLICATION_JSON) 
                    .build());

            ClassicHttpResponse response = (ClassicHttpResponse) venta.execute(request);
            InputStream is = response.getEntity().getContent();
            return mapper.readValue(is, VentaDetalleModel.class);
        }
    }
    
    public VentaDetalleModel updateDetalle(int id, VentaDetalleModel c) throws Exception {
        try (CloseableHttpClient venta = HttpClients.createDefault()){
            HttpPut request = new HttpPut(BASE_URL+"/update/"+id);
            String json = mapper.writeValueAsString(c);
                        System.out.println(json);
            
            request.setEntity(EntityBuilder.create()
                    .setText(json)
                    .setContentType(ContentType.APPLICATION_JSON)
                    .build());
            ClassicHttpResponse response = (ClassicHttpResponse) venta.execute(request);
            InputStream is = response.getEntity().getContent();
            return mapper.readValue(is, VentaDetalleModel.class);
        }
    }      
}
