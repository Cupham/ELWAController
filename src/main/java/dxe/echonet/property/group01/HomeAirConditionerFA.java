package dxe.echonet.property.group01;


import org.json.JSONObject;

import dxe.echonet.property.ELProperty;
import echowand.common.EPC;

public class HomeAirConditionerFA extends ELProperty {
	public HomeAirConditionerFA() {
		super(EPC.xFA, null, "customFA");

	}

	public HomeAirConditionerFA(byte[] edt) {
		super(EPC.xFA, edt, "customFA");
	}

	@Override
	public byte[] edtFromString(JSONObject input) {
		return null;
	}

	@Override
	public JSONObject edtToStringValue() {
		
		JSONObject obj = null;
		if(edt == null) {
		} else if (edt.length >= 34){
			obj = new JSONObject();
			obj.put("co2Concentration", Byte.toUnsignedInt(edt[32])*256+ Byte.toUnsignedInt(edt[33]));
		}
		return obj;
	}

}
