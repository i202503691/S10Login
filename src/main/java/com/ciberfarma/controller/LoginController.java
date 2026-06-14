package com.ciberfarma.controller;



import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.ciberfarma.dto.AutenticacionFilter;
import com.ciberfarma.service.AutenticacionService;
import com.ciberfarma.util.Alert;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("login")
@RequiredArgsConstructor
public class LoginController {
		private final AutenticacionService autenticacionService;
		
		@GetMapping("iniciar-sesion")
		public String iniciarsesion(@ModelAttribute AutenticacionFilter filter, Model model, RedirectAttributes flash, HttpSession session) {
			
			var usuario = autenticacionService.autenticathe(filter);
			
			if(usuario == null) {
				var mensaje = Alert.sweetAlertError("Cuenta y/o clave inválido");
				model.addAttribute("alert",mensaje);
				model.addAttribute("filter",filter);
				
				
				return "login";
				
			}
			
			//Guardamos datos necesarios en sesión
			
			session.setAttribute("idUsuario", usuario.getIdUsuario());
			session.setAttribute("fullName", usuario.getFullName());
			
			var toast = Alert.sweetToast("Bienvenido "+usuario.getFullName(), "success", 5000);
			flash.addFlashAttribute("toast",toast);
			
			
			return "redirect:/dashboard";
		}
}
