package com.mx.Lambda;

import java.util.List;

@FunctionalInterface
interface CalcularPromedio {
    double calculateAverage(List<Alumno> alumnos);
}
