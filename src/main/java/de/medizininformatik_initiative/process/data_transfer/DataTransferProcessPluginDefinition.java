package de.medizininformatik_initiative.process.data_transfer;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import de.medizininformatik_initiative.process.data_transfer.spring.config.TransferDataConfig;
import dev.dsf.bpe.v2.ProcessPluginDefinition;

public class DataTransferProcessPluginDefinition implements ProcessPluginDefinition
{
	public static final String VERSION = "2.0.1.0";
	public static final LocalDate RELEASE_DATE = LocalDate.of(2026, 12, 30);

	@Override
	public String getName()
	{
		return "mii-process-data-transfer";
	}

	@Override
	public String getVersion()
	{
		return VERSION;
	}

	@Override
	public LocalDate getReleaseDate()
	{
		return RELEASE_DATE;
	}

	@Override
	public List<String> getProcessModels()
	{
		return List.of("bpe/send.bpmn", "bpe/receive.bpmn");
	}

	@Override
	public List<Class<?>> getSpringConfigurations()
	{
		return List.of(TransferDataConfig.class);
	}

	@Override
	public Map<String, List<String>> getFhirResourcesByProcessId()
	{
		var aReceive = "fhir/ActivityDefinition/data-transfer-receive.xml";
		var aSend = "fhir/ActivityDefinition/data-transfer-send.xml";

		var cDaSeSt = "fhir/CodeSystem/mii-data-set-status.xml";
		var cDaTr = "fhir/CodeSystem/data-transfer.xml";

		var eDaSeStEr = "fhir/StructureDefinition/extension-data-set-status-error.xml";

		var nPrId = "fhir/NamingSystem/mii-project-identifier.xml";
		var nReKeId = "fhir/NamingSystem/mii-receiver-key-id.xml";

		var sSend = "fhir/StructureDefinition/task-data-send.xml";
		var sSendStart = "fhir/StructureDefinition/task-data-send-start.xml";
		var sStatus = "fhir/StructureDefinition/task-data-status.xml";

		var tSendStart = "fhir/Task/task-data-send-start.xml";
		var vDaSeStRe = "fhir/ValueSet/mii-data-set-status-receive.xml";
		var vDaSeStSe = "fhir/ValueSet/mii-data-set-status-send.xml";
		var vDaTr = "fhir/ValueSet/data-transfer.xml";

		return Map.of( //
				ConstantsDataTransfer.PROCESS_NAME_FULL_DATA_RECEIVE, //
				List.of(aReceive, cDaSeSt, cDaTr, eDaSeStEr, nReKeId, nPrId, sSend, vDaSeStRe, vDaTr), //
				ConstantsDataTransfer.PROCESS_NAME_FULL_DATA_SEND, //
				List.of(aSend, cDaSeSt, cDaTr, eDaSeStEr, nReKeId, nPrId, sStatus, sSendStart, tSendStart, vDaSeStSe,
						vDaTr));
	}
}
