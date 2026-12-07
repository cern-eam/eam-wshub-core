package ch.cern.eam.wshub.core.services.material.entities;

import lombok.Getter;
import lombok.Setter;
import net.datastream.schemas.mp_fields.StandardUserDefinedFields;

import java.io.Serializable;

@Setter
@Getter
public class PickTicketPart implements Serializable {
    String partCode;
    String pickTicket;
    Long quantity;
    private StandardUserDefinedFields userDefinedFields;
}
