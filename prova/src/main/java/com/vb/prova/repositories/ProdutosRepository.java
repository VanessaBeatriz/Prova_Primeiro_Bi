package com.vb.prova.repositories;

import com.vb.prova.models.ProdutosModel;
import org.hibernate.type.descriptor.converter.spi.JpaAttributeConverter;

public interface ProdutosRepository extends JpaAttributeConverter<ProdutosModel, Long> {
}
