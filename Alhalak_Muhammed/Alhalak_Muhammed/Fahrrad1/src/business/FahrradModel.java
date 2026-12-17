package business;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Vector;

import fileCreatorsAlhalak.ReaderConcreteCreatorAlhalak_AB;
import fileCreatorsAlhalak.ReaderCreatorAlhalak;
import fileCreatorsAlhalak.ReaderProductAlhalak;
import ownUtil.ObservableMuhammedAlhalak;
import ownUtil.ObserverMuhammedAlhalak;

public class FahrradModel implements ObservableMuhammedAlhalak {
	private ArrayList<Fahrrad> fahrrads = new ArrayList<>();
	public ArrayList<Fahrrad> getFahrrads() {
		return fahrrads;
	}

	private Vector<ObserverMuhammedAlhalak> observers = new Vector<ObserverMuhammedAlhalak>();

	private static FahrradModel instance = null;

	public static FahrradModel getInstance() {
		if (instance == null) {
			instance = new FahrradModel();
		}
		return instance;
	}

	private FahrradModel() {}


	public void addFahrrad(Fahrrad fahrrad) {
		this.fahrrads.add(fahrrad);
		this.notifyObserversMuhammedAlhalak();
	}

	public void leseAusDatei(String typ) throws IOException {
		ReaderCreatorAlhalak creatorAlhalak = new ReaderConcreteCreatorAlhalak_AB();
		ReaderProductAlhalak productAlhalak = creatorAlhalak.factoryMethod(typ);

		String[] zeile = productAlhalak.leseAusDatei();
		addFahrrad(new Fahrrad(zeile[0], zeile[1], zeile[2], zeile[3].charAt(0), zeile[4].split("_")));

		productAlhalak.schliesseDatei();

	}

	public void schreibeFahrraederInCsvDatei() throws IOException {
		BufferedWriter aus = new BufferedWriter(new FileWriter("FahrraederAusgabe.csv", true));
		for (Fahrrad fahrrad : fahrrads) {
			aus.write(fahrrad.gibFahrradZurueck(';'));
		}
		aus.close();
	}

	@Override
	public void addObserverMuhammemdAlhalak(ObserverMuhammedAlhalak obs) {
		this.observers.addElement(obs);

	}

	@Override
	public void removeObserverMuhammedAlhalak(ObservableMuhammedAlhalak obs) {
		this.observers.removeElement(obs);

	}

	@Override
	public void notifyObserversMuhammedAlhalak() {
		for (ObserverMuhammedAlhalak obs : this.observers) {
			obs.updateMuhammedAlhalak();

		}
	}
}