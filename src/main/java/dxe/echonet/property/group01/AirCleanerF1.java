package dxe.echonet.property.group01;

import org.json.JSONObject;

import dxe.echonet.property.ELProperty;
import echowand.common.EPC;

public class AirCleanerF1 extends ELProperty {
	public AirCleanerF1() {
		super(EPC.xF1, null, "customF1");

	}

	public AirCleanerF1(byte[] edt) {
		super(EPC.xF1, edt, "customF1");
	}

	@Override
	public byte[] edtFromString(JSONObject input) {
		return null;
	}

	@Override
	public JSONObject edtToStringValue() {
		JSONObject obj = null;
		if(edt == null) {
		} else if (edt.length == 40){
			obj = new JSONObject();
			obj.put("gasContaminationValue", Byte.toUnsignedInt(edt[0]));
			obj.put("dustValue",  Byte.toUnsignedInt(edt[1]));
			obj.put("illuminanceValue", Byte.toUnsignedInt(edt[2]));
			obj.put("temperature", Byte.toUnsignedInt(edt[3]));
			obj.put("humidity", Byte.toUnsignedInt(edt[4]));
			//obj.put("pm25", Byte.toUnsignedInt(edt[27]) + Byte.toUnsignedInt(edt[28])*256);
			obj.put("pm25", Byte.toUnsignedInt(edt[27])*256 + Byte.toUnsignedInt(edt[28]));
			obj.put("totalHumidificationAmount", Byte.toUnsignedInt(edt[38]) + Byte.toUnsignedInt(edt[39])*256);
		} else if (edt.length == 43){
			obj = new JSONObject();
			obj.put("gasContaminationValue", Byte.toUnsignedInt(edt[0]));
			obj.put("dustValue",  Byte.toUnsignedInt(edt[1]));
			obj.put("illuminanceValue", Byte.toUnsignedInt(edt[2]));
			obj.put("temperature", Byte.toUnsignedInt(edt[3]));
			obj.put("humidity", Byte.toUnsignedInt(edt[4]));
			//obj.put("pm25", Byte.toUnsignedInt(edt[27]) + Byte.toUnsignedInt(edt[28])*256);
			obj.put("pm25", Byte.toUnsignedInt(edt[27])*256 + Byte.toUnsignedInt(edt[28]));
			obj.put("totalHumidificationAmount", Byte.toUnsignedInt(edt[38]) + Byte.toUnsignedInt(edt[39])*256);
			obj.put("numberOfParticle", Byte.toUnsignedInt(edt[40]) + Byte.toUnsignedInt(edt[41])*256 + Byte.toUnsignedInt(edt[42])*256*256);
		}
		return obj;
	}

}
