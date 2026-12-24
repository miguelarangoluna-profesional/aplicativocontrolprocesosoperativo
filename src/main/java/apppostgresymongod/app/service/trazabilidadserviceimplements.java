package apppostgresymongod.app.service;

import apppostgresymongod.app.dao.trazabilidadDAO;
import apppostgresymongod.app.domain.programacionevento;
import apppostgresymongod.app.domain.trazabilidad;
import apppostgresymongod.app.domain.usuario;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class trazabilidadserviceimplements implements trazabilidadservice{

    @Autowired
    private trazabilidadDAO tdao;
    
    @Autowired
    private programacioneventoservice pgservice;
    
    @Autowired
    private usuarioservice uservice;
    
    @Override
    @Transactional(readOnly = true)
    public List<trazabilidad> listartrazabilidad() {
        return (List<trazabilidad>) tdao.findAll();
    }

    @Override
    @Transactional()
    public void guardartrazabilidad(trazabilidad t) {
        tdao.save(t);
    }

    @Override
    @Transactional()
    public void eliminartrazabilidad(trazabilidad t) {
        tdao.delete(t);
    }

    @Override
    @Transactional(readOnly = true)
    public trazabilidad buscartrazabilidad(trazabilidad t) {
        return tdao.findById(t.getCodigotrazabilidad()).orElse(null);
    }

    @Override
    public void guardartrabalidadprogramacion(trazabilidad t, int codeprograma) {
        programacionevento pg = new programacionevento();
        pg.setCodigoprogramacion(codeprograma);
        pg = pgservice.buscarprogramacion(pg);
        pg.setEstadoasignacion("asignado");
        t.setProgramaasignado(pg);
        guardartrazabilidad(t);
    }

    @Override
    public List<trazabilidad> consultatrazabilidaporservicio(Integer codigo) {
        return tdao.findByProgramaasignado_Servicio_Codigoservicio(codigo);
    }

    @Override
    @Transactional()
    public void guardartareas(List<trazabilidad> tareas, Integer codeprograma) {
        programacionevento pe = new programacionevento();
        pe.setCodigoprogramacion(codeprograma);
        pe = pgservice.buscarprogramacion(pe);
        trazabilidad tr = new trazabilidad();
        
        for(trazabilidad actividades : tareas){
            actividades.setProgramaasignado(pe);
            tdao.save(actividades);
        }
    }

    @Override
    public Long contaractividades() {
        return tdao.countBy();
    }

    @Override
    @Transactional(readOnly = true)
    public void deletetrazabilidad(int codigo) {
        tdao.deleteById(codigo);
    }

    @Override
    @Transactional
    public void borradodirecto(int codigo) {
        tdao.eliminaregistro(codigo);
    }

    @Override
    @Transactional(readOnly = true)
    public List<trazabilidad> usuariopornombretrazabilidad(String nombreusuario) {
        return tdao.findByProgramaasignado_Empleado_Listausuario_Nombre(nombreusuario);
    }

    @Override
    public Long contadorpornombre(String nombre) {
        return tdao.countByProgramaasignado_Empleado_Listausuario_Nombre(nombre);
    }

    @Override
    public String buscarolpornombre(String nombre) {
        usuario us = new usuario();
        us.setNombre(nombre);
        us = uservice.buscarpornombre(nombre);
        String nombrerol = us.getRol().getCargo();
        String[] partes = nombrerol.split("_");
        nombrerol = partes[1];
        return nombrerol;
    }
    
    
    
    
}
