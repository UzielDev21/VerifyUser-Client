package com.SistemaConCorreo.VerifyUser_Client.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("usuario")
public class UsuarioController {

    @GetMapping("/index")
    public String Index() {
        return "index";
    }

    @GetMapping("/registrar")
    public String Registrar() {
        return "registro";
    }

}
