package com.aula2.demo.controller;

import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api")
public class SistemaController {


    // ATIVIDADE 1 - SAUDAÇÃO

    @GetMapping("/saudacao/{nome}")
    public String saudacao(@PathVariable String nome) {
        return "Olá, " + nome + "! Bem-vindo(a) ao Spring Boot!";
    }


    // ATIVIDADE 1 - SOMA

    @GetMapping("/soma/{numero1}/{numero2}")
    public Integer soma(@PathVariable Integer numero1,
                        @PathVariable Integer numero2) {

        return numero1 + numero2;
    }


    // ATIVIDADE 1 - INFO SISTEMA

    @GetMapping("/info")
    public String info() {
        return "Aplicação Spring Boot funcionando!\n" +
                "Java: " + System.getProperty("java.version") + "\n" +
                "Data/Hora: " + LocalDateTime.now();
    }


    // ATIVIDADE 2 - INFO SISTEMA

    @GetMapping("/sistema/info")
    public String infoSistema() {
        return "Sistema de Estudantes\n" +
                "Versão 1.0\n" +
                "Java: " + System.getProperty("java.version") + "\n" +
                "Data/Hora: " + LocalDateTime.now() + "\n" +
                "Status: Operacional";
    }


    // ATIVIDADE 2 - LISTAR CURSOS

    @GetMapping("/cursos")
    public List<String> listarCursos() {
        return List.of(
                "Engenharia de Software",
                "Ciência da Computação",
                "Sistemas de Informação",
                "Análise e Desenvolvimento de Sistemas",
                "Engenharia da Computação"
        );
    }


    // ATIVIDADE 2 - CURSO POR ID

    @GetMapping("/cursos/{id}")
    public String buscarCurso(@PathVariable Integer id) {

        List<String> cursos = List.of(
                "Engenharia de Software",
                "Ciência da Computação",
                "Sistemas de Informação",
                "Análise e Desenvolvimento de Sistemas",
                "Engenharia da Computação"
        );

        if (id > 0 && id <= cursos.size()) {
            return cursos.get(id - 1);
        }

        return "Curso não encontrado";
    }


    // ATIVIDADE 2 - ESTUDANTE

    @GetMapping("/estudantes/{matricula}")
    public String buscarEstudante(@PathVariable String matricula) {

        if (matricula.equals("2024001")) {
            return "Matrícula: 2024001\nNome: Ana Clara\nCurso: Engenharia de Software\nSemestre: 5º";
        }

        if (matricula.equals("2024002")) {
            return "Matrícula: 2024002\nNome: João Silva\nCurso: Ciência da Computação\nSemestre: 3º";
        }

        if (matricula.equals("2024003")) {
            return "Matrícula: 2024003\nNome: Maria Souza\nCurso: Sistemas de Informação\nSemestre: 2º";
        }

        return "Estudante não encontrado";
    }


    // ATIVIDADE 2 - ENDPOINT CRIATIVO

    @GetMapping("/estudantes/curso/{curso}")
    public String buscarPorCurso(@PathVariable String curso) {

        if (curso.equalsIgnoreCase("Engenharia de Software")) {
            return "Ana Clara - 2024001";
        }

        if (curso.equalsIgnoreCase("Ciência da Computação")) {
            return "João Silva - 2024002";
        }

        if (curso.equalsIgnoreCase("Sistemas de Informação")) {
            return "Maria Souza - 2024003";
        }

        return "Nenhum estudante encontrado para esse curso.";
    }
}