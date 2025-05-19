package seng201.team0.models;

import java.util.HashSet;
import java.util.Set;

public class Part {

    private final PartType partType;
    private PartQuality partQuality;


    //
    private Set<PartQuality> ownedQualities;
    private PartQuality currentQuality;

    public Part(PartType partType, PartQuality partQuality) {
        this.partType = partType;
        this.partQuality = partQuality;

        //
//        this.ownedQualities = new HashSet<>();
//        this.ownedQualities.add(PartQuality.OK);
//        this.currentQuality = PartQuality.OK;
    }

    public PartType getPartType() {
        return partType;
    }

    public PartQuality getPartQuality() {
        return partQuality;
    }

//    public PartQuality getCurrentQuality() {
//    return this.currentQuality;
//    }
//
//    public Set<PartQuality> getOwnedQualitys() {
//        return this.ownedQualities;
//    }
//
//    public void buyQuality(PartQuality partQuality) {
//        if (!ownedQualities.contains(partQuality)) {
//            ownedQualities.add(partQuality);
//
//        } else {
//            System.out.println("Already purchased");
//        }
//    }

}
