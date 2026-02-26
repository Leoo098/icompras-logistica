package com.leodev.icompras.logistica.subscriber.representation;

import com.leodev.icompras.logistica.model.StatusPedido;

public record AtualizacaoFaturamentoRepresentation(Long codigo, StatusPedido status, String urlNotaFiscal) {
}
