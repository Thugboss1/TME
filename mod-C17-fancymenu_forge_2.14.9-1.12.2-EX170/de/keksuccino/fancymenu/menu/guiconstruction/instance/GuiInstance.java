// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.guiconstruction.instance;

import de.keksuccino.fancymenu.menu.guiconstruction.GuiConstructor;
import java.util.List;
import java.lang.reflect.Constructor;
import net.minecraft.client.gui.GuiScreen;

public class GuiInstance
{
    protected GuiScreen instance;
    protected Constructor<?> con;
    protected List<Object> paras;
    protected Class<?> gui;
    
    public GuiInstance(final Constructor<?> con, final List<Object> paras, final Class<?> gui) {
        this.con = con;
        this.paras = paras;
        this.gui = gui;
        this.createInstance();
    }
    
    protected void createInstance() {
        try {
            if (this.paras.isEmpty()) {
                this.instance = (GuiScreen)this.con.newInstance(new Object[0]);
            }
            else {
                this.instance = (GuiScreen)this.con.newInstance(this.paras.toArray(new Object[0]));
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public GuiScreen getInstance() {
        return this.instance;
    }
    
    protected Object findParameter(final Class<?> type) {
        return GuiConstructor.findParameterOfType(type);
    }
}
