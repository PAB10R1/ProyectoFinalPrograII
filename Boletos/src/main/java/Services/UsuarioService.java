
package Services;

import Models.UsuarioModel;
import com.fasterxml.jackson.annotation.JsonInclude;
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


public class UsuarioService {
    private static final String BASE_URL = "https://apiproyectoii.onrender.com/api/usuarios"; 
    private static final ObjectMapper mapper = new ObjectMapper(); 


    public List<UsuarioModel> getUsuario() throws Exception { 
        try (CloseableHttpClient usuario = HttpClients.createDefault()) {
            HttpGet request = new HttpGet(BASE_URL+"/read"); 
            ClassicHttpResponse response = (ClassicHttpResponse) usuario.execute(request); 
            InputStream is = response.getEntity().getContent();
            return mapper.readValue(is, new TypeReference<List<UsuarioModel>>() {});
        }
    }
    
    public UsuarioModel getUsuarioById(int id) throws Exception { 
        try (CloseableHttpClient usuario = HttpClients.createDefault()) {
            HttpGet request = new HttpGet(BASE_URL + "/read?id_usuario=" + id); 
            ClassicHttpResponse response = (ClassicHttpResponse) usuario.execute(request); 
            InputStream is = response.getEntity().getContent();

            // Leer un solo objeto PartidoModel
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(is, UsuarioModel.class);
        }
    }
    
    public UsuarioModel createUsuario(UsuarioModel c) throws Exception {
        try (CloseableHttpClient usuario = HttpClients.createDefault()) {
            HttpPost request = new HttpPost(BASE_URL + "/create");
            String json = mapper.writeValueAsString(c); 
            


            request.setEntity(EntityBuilder.create()
                    .setText(json)
                    .setContentType(ContentType.APPLICATION_JSON) 
                    .build());

            ClassicHttpResponse response = (ClassicHttpResponse) usuario.execute(request);
            InputStream is = response.getEntity().getContent();
            return mapper.readValue(is, UsuarioModel.class);
        }
    }
    
    public UsuarioModel updateUsuario(int id, UsuarioModel c) throws Exception {
        mapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);
        try (CloseableHttpClient usuario = HttpClients.createDefault()){
            HttpPut request = new HttpPut(BASE_URL+"/update/"+id);
            String json = mapper.writeValueAsString(c);
                        System.out.println(json);
            
            request.setEntity(EntityBuilder.create()
                    .setText(json)
                    .setContentType(ContentType.APPLICATION_JSON)
                    .build());
            ClassicHttpResponse response = (ClassicHttpResponse) usuario.execute(request);
            InputStream is = response.getEntity().getContent();
            return mapper.readValue(is, UsuarioModel.class);
        }
    }
    
    public UsuarioModel login(String username, String password) throws Exception {
        try (CloseableHttpClient client = HttpClients.createDefault()) {
            HttpPost request = new HttpPost(BASE_URL + "/login");
            String json = "{ \"username\": \"" + username + "\", \"password\": \"" + password + "\" }";

            request.setEntity(EntityBuilder.create()
                    .setText(json)
                    .setContentType(ContentType.APPLICATION_JSON)
                    .build());

            ClassicHttpResponse response = (ClassicHttpResponse) client.execute(request);

            int statusCode = response.getCode();
            if (statusCode != 200) {
                throw new Exception("Error en login: Código " + statusCode);
            }

            InputStream is = response.getEntity().getContent();

            ObjectMapper mapper = new ObjectMapper();
            var jsonNode = mapper.readTree(is);
            var userNode = jsonNode.get("user");

            if (userNode == null || userNode.isNull()) {
                throw new Exception("Usuario o contraseña incorrectos.");
            }

            return mapper.treeToValue(userNode, UsuarioModel.class);
        }
    }
    
    
    
}
