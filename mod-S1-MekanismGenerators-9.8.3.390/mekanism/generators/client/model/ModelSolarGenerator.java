// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.client.model;

import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelSolarGenerator extends ModelBase
{
    ModelRenderer solarPanel;
    ModelRenderer solarPanelBottom;
    ModelRenderer solarPanelConnector;
    ModelRenderer solarPanelRod2;
    ModelRenderer solarPanelPipeConnector;
    ModelRenderer solarPanelPort;
    ModelRenderer solarPanelRod1;
    ModelRenderer solarPanelPipeBase;
    
    public ModelSolarGenerator() {
        this.field_78090_t = 64;
        this.field_78089_u = 64;
        (this.solarPanel = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(0.0f, 0.0f, 0.0f, 16, 2, 16);
        this.solarPanel.func_78793_a(-8.0f, 13.0f, -8.0f);
        this.solarPanel.func_78787_b(64, 64);
        this.solarPanel.field_78809_i = true;
        this.setRotation(this.solarPanel, 0.0f, 0.0f, 0.0f);
        (this.solarPanelBottom = new ModelRenderer((ModelBase)this, 0, 18)).func_78789_a(0.0f, 0.0f, 0.0f, 14, 1, 14);
        this.solarPanelBottom.func_78793_a(-7.0f, 15.0f, -7.0f);
        this.solarPanelBottom.func_78787_b(64, 64);
        this.solarPanelBottom.field_78809_i = true;
        this.setRotation(this.solarPanelBottom, 0.0f, 0.0f, 0.0f);
        (this.solarPanelConnector = new ModelRenderer((ModelBase)this, 0, 33)).func_78789_a(0.0f, 0.0f, 0.0f, 4, 2, 4);
        this.solarPanelConnector.func_78793_a(-2.0f, 15.0f, -2.0f);
        this.solarPanelConnector.func_78787_b(64, 64);
        this.solarPanelConnector.field_78809_i = true;
        this.setRotation(this.solarPanelConnector, 0.0f, 0.0f, 0.0f);
        (this.solarPanelRod2 = new ModelRenderer((ModelBase)this, 16, 33)).func_78789_a(0.0f, 0.0f, 0.0f, 2, 3, 2);
        this.solarPanelRod2.func_78793_a(-1.0f, 19.0f, -1.0f);
        this.solarPanelRod2.func_78787_b(64, 64);
        this.solarPanelRod2.field_78809_i = true;
        this.setRotation(this.solarPanelRod2, 0.0f, 0.0f, 0.0f);
        (this.solarPanelPipeConnector = new ModelRenderer((ModelBase)this, 24, 33)).func_78789_a(0.0f, 0.0f, 0.0f, 3, 3, 3);
        this.solarPanelPipeConnector.func_78793_a(-1.5f, 18.0f, -1.5f);
        this.solarPanelPipeConnector.func_78787_b(64, 64);
        this.solarPanelPipeConnector.field_78809_i = true;
        this.setRotation(this.solarPanelPipeConnector, 0.0f, 0.0f, 0.0f);
        (this.solarPanelPort = new ModelRenderer((ModelBase)this, 0, 44)).func_78789_a(0.0f, 0.0f, 0.0f, 8, 1, 8);
        this.solarPanelPort.func_78793_a(-4.0f, 23.0f, -4.0f);
        this.solarPanelPort.func_78787_b(64, 64);
        this.solarPanelPort.field_78809_i = true;
        this.setRotation(this.solarPanelPort, 0.0f, 0.0f, 0.0f);
        (this.solarPanelRod1 = new ModelRenderer((ModelBase)this, 16, 33)).func_78789_a(0.0f, 0.0f, 0.0f, 2, 3, 2);
        this.solarPanelRod1.func_78793_a(-1.0f, 16.0f, -1.0f);
        this.solarPanelRod1.func_78787_b(64, 64);
        this.solarPanelRod1.field_78809_i = true;
        this.setRotation(this.solarPanelRod1, 0.0f, 0.0f, 0.0f);
        (this.solarPanelPipeBase = new ModelRenderer((ModelBase)this, 0, 39)).func_78789_a(0.0f, 0.0f, 0.0f, 4, 1, 4);
        this.solarPanelPipeBase.func_78793_a(-2.0f, 22.0f, -2.0f);
        this.solarPanelPipeBase.func_78787_b(64, 64);
        this.solarPanelPipeBase.field_78809_i = true;
        this.setRotation(this.solarPanelPipeBase, 0.0f, 0.0f, 0.0f);
    }
    
    public void render(final float size) {
        this.solarPanel.func_78785_a(size);
        this.solarPanelBottom.func_78785_a(size);
        this.solarPanelConnector.func_78785_a(size);
        this.solarPanelRod2.func_78785_a(size);
        this.solarPanelPipeConnector.func_78785_a(size);
        this.solarPanelPort.func_78785_a(size);
        this.solarPanelRod1.func_78785_a(size);
        this.solarPanelPipeBase.func_78785_a(size);
    }
    
    private void setRotation(final ModelRenderer model, final float x, final float y, final float z) {
        model.field_78795_f = x;
        model.field_78796_g = y;
        model.field_78808_h = z;
    }
}
