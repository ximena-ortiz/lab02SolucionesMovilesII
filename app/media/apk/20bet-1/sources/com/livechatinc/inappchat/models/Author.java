package com.livechatinc.inappchat.models;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
/* loaded from: classes5.dex */
public class Author {
    @SerializedName("name")
    @Expose
    private String name;

    public String getName() {
        return this.name;
    }

    public String toString() {
        return "Author{name='" + this.name + "'}";
    }
}
