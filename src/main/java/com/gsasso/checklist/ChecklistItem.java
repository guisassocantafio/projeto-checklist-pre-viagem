package com.gsasso.checklist;

public class ChecklistItem {
    private String description;
    private boolean checked;

    public ChecklistItem(String description) {
        this.description = description;
        this.checked = false;
    }

    public String getDescription() {
        return description;
    }

    public boolean isChecked() {
        return checked;
    }

    public void setChecked() {
        checked = true;
    }

    @Override
    public String toString() {
        return(checked?"[✔] " + description:"[ ] " + description);
    }
}
