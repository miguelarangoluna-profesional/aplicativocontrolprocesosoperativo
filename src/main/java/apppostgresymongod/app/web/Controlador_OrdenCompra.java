package apppostgresymongod.app.web;

import apppostgresymongod.app.domain.cliente;
import apppostgresymongod.app.domain.ordencompra;
import apppostgresymongod.app.service.clienteservice;
import apppostgresymongod.app.service.ordencompraservice;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

//@RestController
@Controller
@Slf4j
public class Controlador_OrdenCompra {
    
    @Autowired
    private ordencompraservice ocservice;
    
    @Autowired
    private clienteservice clservice;
    
    @GetMapping("/listarordencompra")
    public ResponseEntity listarordencompra(Model modelo){
        var lista = ocservice.listarordencompra();
        return ResponseEntity.ok("lista de ordenes de compra: "+lista);
    }
    
    @GetMapping("/listordenecompra")
    public String listadeordenescompra(Model modelo){
        modelo.addAttribute("listaordencompra",ocservice.listarordencompra());
        return "ordencompra/listarordencompra";
    }
    
    @PostMapping("/guardarordencompra")
    public String guardarordencompra(@Valid @ModelAttribute("ordencompra") ordencompra oc,
            BindingResult errores,
            @RequestParam ("codigocliente") int codigo){
        if(errores.hasErrors()){
            System.out.println("Debe diligenciar los campos vacios");
        }
        System.out.println("el codigo del cliente es: "+codigo);
        cliente c = new cliente();
        c.setCodigocliente(codigo);
        c = clservice.buscacliente(c);
        log.info("El cliente buscado es: {}",c);
        oc.setCliente(c);
        ocservice.guardarordencompra(oc);
        return "redirect:/listordenecompra";
    }
    
    @GetMapping("/eliminarordencompra/{codigo}")
    public String delordencompra(@PathVariable ("codigo")int idoc,
            Model modelo){
        System.out.println("el codigo recibido es: "+idoc);
        ordencompra oc = new ordencompra();
        oc.setCodigoordencompra(idoc);
        ocservice.eliminarordencompra(oc);
        return "redirect:/listordenecompra";
    }
    
    
    
    @GetMapping("/agregarcompra")
    public String addordencompra(Model modelo){
        modelo.addAttribute("listacliente", clservice.listarcliente());
        modelo.addAttribute("ordencompra", new ordencompra());
        return "ordencompra/formularioordencompra";
    }
    
}
