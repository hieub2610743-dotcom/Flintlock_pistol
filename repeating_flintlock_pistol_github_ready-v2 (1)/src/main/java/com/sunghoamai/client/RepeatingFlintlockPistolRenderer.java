package com.sunghoamai.client;

import com.sunghoamai.item.RepeatingFlintlockPistolItem;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class RepeatingFlintlockPistolRenderer extends GeoItemRenderer<RepeatingFlintlockPistolItem> {
    public RepeatingFlintlockPistolRenderer() {
        super(new RepeatingFlintlockPistolModel());
    }
}
