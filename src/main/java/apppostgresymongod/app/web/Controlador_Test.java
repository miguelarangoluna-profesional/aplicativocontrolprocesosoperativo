package apppostgresymongod.app.web;

import apppostgresymongod.app.domain.adicional;
import apppostgresymongod.app.domain.empleado;
import apppostgresymongod.app.domain.producto;
import apppostgresymongod.app.domain.trazabilidad;
import apppostgresymongod.app.procesos.leerlista;
import apppostgresymongod.app.service.empleadoservice;
import apppostgresymongod.app.service.productoservice;
import apppostgresymongod.app.service.programacioneventoservice;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@Slf4j
public class Controlador_Test {

    @Autowired
    private productoservice pservice;
    
    @Autowired
    private programacioneventoservice pgservice;
    
    @Autowired
    private empleadoservice eservice;

    @GetMapping("/pruebasgenerales")
    public String pruebasgenerales(Model modelo, @RequestParam("texto") String texto, @RequestParam("estado") boolean estado) {
        String sr = "Miguel Arcadio Arango Luna";
        log.info("texto es: {} y estado {}", texto, estado);
        modelo.addAttribute("usuario", sr);
        modelo.addAttribute("validar", texto);
        modelo.addAttribute("esurgente", estado);
        return "test/test1";
    }

    @GetMapping("/pruebaclassappdend")
    public String pruebasgenerales1(Model modelo) {
        String sr = "Miguel Arcadio Arango Luna";
        String texto = "activo";
        log.info("texto es: {} ", texto);
        String pro = "No aprobado";
        boolean variable = true;
        modelo.addAttribute("usuario", sr);
        modelo.addAttribute("validar", texto);
        modelo.addAttribute("estado", pro);
        modelo.addAttribute("opcionmenu", "productos");
        modelo.addAttribute("parrafo", "parrafoclase");
        modelo.addAttribute("esurgente", variable);
        return "test/test1";
    }

    
    
    @GetMapping("/inicio")
    public String inicio() {
        System.out.println("inicio");
        return "redirect:/";
    }

    @GetMapping("/productos")
    public String productosregistros() {
        System.out.println("registrar productos");
        return "redirect:/";
    }

    @GetMapping("/reportes")
    public String reportes() {
        System.out.println("reportes");
        return "redirect:/";
    }

    @GetMapping("/pruebatestvistacontrolador")
    public String vistaviewcontrolador() {
        return "redirect:/";
    }

    @GetMapping("/practicastream")
    public String practicastream(RedirectAttributes redireccionar) {
        var lista = pservice.listarproducto();
        List<producto> descripcion = pservice.listarproducto();
        List<Integer> descripcionproducto = descripcion.stream().
                map(a -> a.getAdicionales().get(2).cantidad()).collect(Collectors.toList());

//        List<adicionales> detalle = lista.stream().
//                map(a ->a.getAdicionales().get(0))
        descripcionproducto.forEach(System.out::println);

//        lista.forEach(System.out::println);
        List<Object> listaobjetos = lista.stream().
                collect(Collectors.toList());
        redireccionar.addFlashAttribute("mensaje", listaobjetos);
        return "redirect:/";
    }

    @GetMapping("/listatest")
    public String listatest(Model modelo, Authentication auth) {
        UserDetails userdetail = (UserDetails) auth.getPrincipal();
        System.out.println("el nombre es: "+userdetail.getUsername());
        System.out.println("la clave es: "+userdetail.getPassword());
        modelo.addAttribute("empleado", new empleado());
        modelo.addAttribute("listaproducto", pservice.listarproducto());
        return "test/listatest";
    }

    @PostMapping("/guardarproducto")
    public String guardarproducto(producto p) {
        log.info("el producto a guardar es: " + p);
        p.setFechacreacion(LocalDate.now());
        p.setFechaupdate(LocalDate.now());
        pservice.guardarproducto(p);
        return "redirect:/listatest";
    }

    @GetMapping("/agregarproductotest")
    public ModelAndView agregarproducto(@ModelAttribute("producto") producto p) {
        return new ModelAndView("test/formulariotest");
    }

    @GetMapping("/eliminarproducto")
    public String eliminaproducto(producto p) {
        pservice.eliminarproducto(p);
        System.out.println("codigo del producto: " + p);
        return "redirect:/listatest";
    }

    @GetMapping("/editarproducto/{codigoproducto}")
    public String editaproducto(producto p, Model modelo) {
        p = pservice.buscarproducto(p);
        modelo.addAttribute("producto", p);
        return "test/formulariotest";
    }

    @GetMapping("/optionproducto/{codigoproducto}")
    public String opcionproducto(producto p) {
        return "redirect:/";
    }

    @GetMapping("/practicatestplantilla")
    public String pruebageneralplantilla(empleado e) {
        return "test/practicaplantilla";
    }

    @GetMapping("/enviandodatospath/{codigo}")
    public String enviardatos(@PathVariable String codigo) {
        System.out.println("codigo " + codigo);
        return "redirect:/";
    }

    @GetMapping("/enviandodatospractica/{id}")
    public String enviandodatospractica(@PathVariable String id,
            @RequestParam("accion") String evento) {
        System.out.println("codigo: " + id);
        System.out.println("evento: " + evento);
        return "redirect:/";
    }

    @GetMapping("/enviandodato")
    public String enviandodato(
            @RequestParam("nombre")String nombre,
            @RequestParam int cedula
    ) {
        System.out.println("nombre: "+nombre);
        System.out.println("cedula: "+cedula);
        return "redirect:/";
    }
    
    @PostMapping("/formulariouno")
    public String formulariotest(@ModelAttribute empleado e,
            @RequestParam String accion,
            Model modelo){
        log.info("accion {}",accion);
        log.info("los datos del empleado son: {}",e);
        modelo.addAttribute("empleado", e);
        modelo.addAttribute("listaproducto", pservice.listarproducto());
        return "test/listatest";
    }

    @GetMapping("/formulariogeneral")
    public String formulariogeneral(empleado e,Model modelo){
        var lista = eservice.listarempleado();
        modelo.addAttribute("listaempleado", lista);
        modelo.addAttribute("empleado",new empleado());
        return "redirect:/";
    }
    
    @GetMapping("/formulariotestswitch")
    public String formulariotestswitch(Model modelo){
        modelo.addAttribute("contadordeprogramas", pgservice.contadorfilas());
        modelo.addAttribute("listaprogramacion", pgservice.listarprogramacion());
        modelo.addAttribute("trazabilidad", new trazabilidad());
        return "test/listapracticatest";
    }
    
    @GetMapping("/test")
    public String pruebatest(RedirectAttributes redireccionar){
        System.out.println("estas en el metodo de prueba test");
        leerlista listadatos;
        List<Object> listaobjeto = List.of(
                List.of("miguel",12402047,"miguelarango3777@hotmail.com"),
                List.of("javier",85270970,"javierarango7@gmail.com"),
                List.of("David",1245344,"davidarango7@gmail.com"));
        
        listaobjeto.forEach(System.out::println);
        
        List<Object> listaobjeto1 = new ArrayList<>();
        
        listaobjeto1.add("miguel");
        listaobjeto1.add("david");
        listaobjeto1.add("javier");
        listaobjeto1.add("maria");
        listaobjeto1.add("ines");
        listaobjeto1.add("miryan");
        
        listaobjeto1.forEach(System.out::println);
        
        List<String> lista2 = listaobjeto1.stream().
                map(a -> (String)a).
                collect(Collectors.toList());
        
        lista2.forEach(System.out::println);
        
        List<Object[]> listavector = listaobjeto.stream().
                map(a -> ((List<?>)a).toArray()).
                collect(Collectors.toList());
        listavector.forEach(System.out::println);
        
        leerlista<String> lee = new leerlista<>("miguel");
        System.out.println("lee "+lee.getDato());
        
        redireccionar.addFlashAttribute("mensajeprueba", "mensaje desde el controlador test");
        return "redirect:/";
    }
    
    public List<?> descifrar(List<?> li){
        List<?> lista=li;
        return lista;
    }
    
}
