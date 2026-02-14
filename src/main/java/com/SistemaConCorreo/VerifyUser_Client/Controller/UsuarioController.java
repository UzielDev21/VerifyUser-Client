package com.SistemaConCorreo.VerifyUser_Client.Controller;

import com.SistemaConCorreo.VerifyUser_Client.ML.Result;
import com.SistemaConCorreo.VerifyUser_Client.ML.Usuario;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("usuario")
public class UsuarioController {

    private static final String urlBase = "http://localhost:8080";

    @GetMapping("/index")
    public String Index() {
        return "index";
    }

    @GetMapping("/registrar")
    public String Registrar(Model model) {

        Usuario usuario = new Usuario();
        model.addAttribute("Usuario", usuario);

        return "registro";
    }

    @PostMapping("/registrar")
    public String Registrar(@ModelAttribute("Usuario") Usuario usuario,
            BindingResult bindingResult, Model model,
            RedirectAttributes redirectAttributes) {

        try {

            RestTemplate restTemplate = new RestTemplate();
            HttpEntity<Usuario> usuarioAdd = new HttpEntity<>(usuario);

            HttpEntity<Result<Usuario>> responseEntityUsuario = restTemplate.exchange(
                    urlBase + "/api/usuario",
                    HttpMethod.POST,
                    usuarioAdd,
                    new ParameterizedTypeReference<Result<Usuario>>() {
            });

            Result resultUsuario = responseEntityUsuario.getBody();

            if (resultUsuario != null && resultUsuario.correct) {

                redirectAttributes.addFlashAttribute("successMessage",
                        "El usuario " + usuario.getUsername() + " se creó con éxito.");

                return "redirect:/auth/login";

            } else {

                redirectAttributes.addFlashAttribute("errorMessage",
                        resultUsuario != null ? resultUsuario.errorMessage : "Error al registrar usuario");

                return "redirect:/usuario/registrar";
            }

        } catch (HttpClientErrorException e) {

            redirectAttributes.addFlashAttribute("errorMessage",
                    "Error: " + e.getStatusCode() + " - " + e.getResponseBodyAsString());

            return "redirect:/usuario/registrar";

        } catch (Exception e) {

            redirectAttributes.addFlashAttribute("errorMessage",
                    "Error inesperado: " + e.getMessage());

            return "redirect:/usuario/registrar";
        }
    }

}
