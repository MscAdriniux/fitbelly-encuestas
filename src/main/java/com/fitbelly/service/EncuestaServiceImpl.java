package com.fitbelly.service;

import com.fitbelly.model.Encuesta;
import com.fitbelly.repository.EncuestaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EncuestaServiceImpl implements EncuestaService {

    @Autowired
    private EncuestaRepository encuestaRepository;

    @Override
    public void guardarEncuesta(Encuesta encuesta) {
        encuestaRepository.save(encuesta);
    }
}