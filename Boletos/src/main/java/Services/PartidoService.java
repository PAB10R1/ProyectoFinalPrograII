
package Services;

import Models.PartidoModel;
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


public class PartidoService {
    private static final String BASE_URL = "https://apiproyectoii.onrender.com/api/partidos"; 
    private static final ObjectMapper mapper = new ObjectMapper(); 

    public List<PartidoModel> getPartido() throws Exception { 
        try (CloseableHttpClient partido = HttpClients.createDefault()) {
            HttpGet request = new HttpGet(BASE_URL+"/read"); 
            ClassicHttpResponse response = (ClassicHttpResponse) partido.execute(request); 
            InputStream is = response.getEntity().getContent();
            return mapper.readValue(is, new TypeReference<List<PartidoModel>>() {});
        }
    }
    
public PartidoModel getPartidoById(int id) throws Exception { 
    try (CloseableHttpClient client = HttpClients.createDefault()) {
        HttpGet request = new HttpGet(BASE_URL + "/read?id_partido=" + id); 
        ClassicHttpResponse response = (ClassicHttpResponse) client.execute(request); 
        InputStream is = response.getEntity().getContent();

        // Leer un solo objeto PartidoModel
        ObjectMapper mapper = new ObjectMapper();
        return mapper.readValue(is, PartidoModel.class);
    }
}
    
    public PartidoModel createPartido(PartidoModel c) throws Exception {
        try (CloseableHttpClient partido = HttpClients.createDefault()) {
            HttpPost request = new HttpPost(BASE_URL + "/create");
            String json = mapper.writeValueAsString(c); 
            


            request.setEntity(EntityBuilder.create()
                    .setText(json)
                    .setContentType(ContentType.APPLICATION_JSON) 
                    .build());

            ClassicHttpResponse response = (ClassicHttpResponse) partido.execute(request);
            InputStream is = response.getEntity().getContent();
            return mapper.readValue(is, PartidoModel.class);
        }
    }
    
    public PartidoModel updatePartido(int id, PartidoModel c) throws Exception {
        try (CloseableHttpClient partido = HttpClients.createDefault()){
            HttpPut request = new HttpPut(BASE_URL+"/update/"+id);
            String json = mapper.writeValueAsString(c);
                        System.out.println(json);
            
            request.setEntity(EntityBuilder.create()
                    .setText(json)
                    .setContentType(ContentType.APPLICATION_JSON)
                    .build());
            ClassicHttpResponse response = (ClassicHttpResponse) partido.execute(request);
            InputStream is = response.getEntity().getContent();
            return mapper.readValue(is, PartidoModel.class);
        }
    }
    
//    public void deleteCancion (int id) throws Exception{
//        try (CloseableHttpClient cancion = HttpClients.createDefault()){
//            HttpDelete request = new HttpDelete (BASE_URL+"/delete"+id);
//            cancion.execute(request).close();
//        }
//    }  
}
