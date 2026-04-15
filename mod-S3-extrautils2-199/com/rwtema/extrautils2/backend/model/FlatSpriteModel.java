// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend.model;

public class FlatSpriteModel extends BoxModel
{
    Box box;
    
    public FlatSpriteModel() {
        this.box = this.addBox(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f);
        for (int i = 1; i < this.box.invisible.length; ++i) {
            this.box.invisible[i] = true;
        }
        this.box.setTexture("[Missing]");
    }
}
