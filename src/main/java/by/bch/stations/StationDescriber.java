package by.bch.stations;

import java.util.Map;

/**
 * Выдаёт короткое описание станции.
 * Описание выбирается по типу станции из Map — без цепочки if/else.
 */
public class StationDescriber {

    /** Набор описаний, привязанных к типу станции. */
    private static final Map<StationType, String> DESCRIPTIONS = Map.of(
            StationType.PASSENGER, "пассажирская станция, посадка и высадка",
            StationType.FREIGHT, "грузовая станция, погрузка и выгрузка",
            StationType.SORTING, "сортировочная станция, формирование составов",
            StationType.TECHNICAL, "техническая станция, ремонт и осмотр составов"
    );

    public String describe(Station station) {
        String description = DESCRIPTIONS.get(station.getType());
        if (description == null) {
            throw new IllegalArgumentException("Неизвестный тип: " + station.getType());
        }
        return station.getName() + ": " + description;
    }
}
