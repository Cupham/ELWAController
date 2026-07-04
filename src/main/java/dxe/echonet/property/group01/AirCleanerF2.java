package dxe.echonet.property.group01;

import org.json.JSONObject;

import dxe.echonet.property.ELProperty;
import echowand.common.EPC;

public class AirCleanerF2 extends ELProperty {
	public AirCleanerF2() {
		super(EPC.xF2, null, "customF2");

	}

	public AirCleanerF2(byte[] edt) {
		super(EPC.xF2, edt, "customF2");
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
			obj.put("odorStainEvaluationLevel", Byte.toUnsignedInt(edt[14]));
			obj.put("dustContanminationEvaluationLevel",  Byte.toUnsignedInt(edt[15]));
			obj.put("pm25EvaluationLevel", Byte.toUnsignedInt(edt[16]));
			obj.put("overallDirtinessLevel", Byte.toUnsignedInt(edt[17]));
		} else if (edt.length == 41){
			obj = new JSONObject();
			obj.put("odorStainEvaluationLevel", Byte.toUnsignedInt(edt[14]));
			obj.put("dustContanminationEvaluationLevel",  Byte.toUnsignedInt(edt[15]));
			obj.put("pm25EvaluationLevel", Byte.toUnsignedInt(edt[16]));
			obj.put("overallDirtinessLevel", Byte.toUnsignedInt(edt[17]));
			obj.put("particleContanminationLevel", Byte.toUnsignedInt(edt[40]));
		}
		return obj;
	}

}
