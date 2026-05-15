package com.cajero.service;

import com.cajero.model.CuentaBancaria;
import com.cajero.exception.SaldoInsuficienteException;
import com.cajero.util.Validador; 
import java.util.ArrayList;
import java.util.List;

public class CajeroService {
    private List<CuentaBancaria> cuentas = new ArrayList<>();
    private static int contadorCbu = 1001; 

    public void guardar(CuentaBancaria cuenta) {
       
        Validador.validarTitular(cuenta.getTitular());
        
        cuenta.setId(contadorCbu++);
        cuentas.add(cuenta);
    }

    public List<CuentaBancaria> listarTodas() {
        return cuentas;
    }

    public CuentaBancaria buscarPorCbu(int cbu) {
        for (CuentaBancaria c : cuentas) {
            if (c.getId() == cbu) return c;
        }
        throw new RuntimeException("No se encontró la cuenta con CBU " + cbu);
    }

    public void retirar(int cbu, double monto) {
        Validador.validarMontoPositivo(monto);
        CuentaBancaria cuenta = buscarPorCbu(cbu);
        
        if (monto > cuenta.getSaldo()) {
            throw new SaldoInsuficienteException("Saldo insuficiente. Tienes: $" + cuenta.getSaldo());
        }
        
        cuenta.setSaldo(cuenta.getSaldo() - monto);
    }

    public void depositar(int cbu, double monto) {
        Validador.validarMontoPositivo(monto);
        CuentaBancaria cuenta = buscarPorCbu(cbu);
        
        cuenta.setSaldo(cuenta.getSaldo() + monto);
    }
}