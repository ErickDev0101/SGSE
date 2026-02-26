package BACKEND;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class SolarController { // <--- ABRE A CLASSE

    @PostMapping("/usuarios/registrar")
    public ResponseEntity<String> registrar(@RequestBody Map<String, String> dados) {
        UsuarioDAO dao = new UsuarioDAO();
        
        boolean sucesso = dao.salvar(
            dados.get("username"), 
            dados.get("email"), 
            dados.get("password")
        );

        if (sucesso) {
            return ResponseEntity.ok("{\"mensagem\": \"Usuário cadastrado com sucesso!\"}");
        } else {
            return ResponseEntity.status(400).body("{\"erro\": \"E-mail já cadastrado.\"}");
        }
    }

} // <--- FECHA A CLASSE