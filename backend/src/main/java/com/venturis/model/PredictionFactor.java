package com.venturis.model;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Prediction Factor
 *
 * Embeddable class representing a factor that contributes to price prediction
 *
 * @author Venturis Team
 */
@Embeddable
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PredictionFactor {

    /**
     * Factor name
     */
    private String name;

    /**
     * Impact score (-100 to 100)
     */
    private Integer impact;

    /**
     * Description of the factor
     */
    private String description;

    /**
     * Category of the factor
     */
    private String category;
}
