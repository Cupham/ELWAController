package dxe.echonet.property.group01;

import java.util.Arrays;

import org.json.JSONObject;

import dxe.echonet.property.ELProperty;
import echowand.common.EPC;

public class HomeAirConditionerF6 extends ELProperty {
	public HomeAirConditionerF6() {
		super(EPC.xF6, null, "customF6");

	}

	public HomeAirConditionerF6(byte[] edt) {
		super(EPC.xF2, edt, "customF6");
	}

	@Override
	public byte[] edtFromString(JSONObject input) {
		return null;
	}

	@Override
	public JSONObject edtToStringValue() {
		JSONObject obj = null;
		if(edt == null) {
		} else if (edt.length >= 128){
			obj = new JSONObject();
			obj.put("humanDetected", humanDetected(Arrays.copyOfRange(edt,17,34 )));
			obj.put("sunshineSensorData",  Byte.toUnsignedInt(edt[55]));
			obj.put("blowingOutAirTemperature",edt[60] * 0.25);
			obj.put("outsideTemperature", edt[127]*0.25);
		}
		return obj;
	}
	private boolean humanDetected(byte[] areaMap) {
		boolean humanDetected = false;
		for (byte val : areaMap) {
			if(val != 0x00) {
				humanDetected = true;
			}
			
		}
		return  humanDetected;
	}

}
