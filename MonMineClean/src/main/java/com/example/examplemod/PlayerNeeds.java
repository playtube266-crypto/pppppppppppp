package com.example.examplemod;

public class PlayerNeeds {
    private float poutine = 100.0f;     // 100 -> 0 (на 0 урон)
    private float mapleSyrup = 100.0f;  // 100 -> 0 (на 0 урон)
    private float anxiety = 0.0f;       // 0 -> 100 (на 100 остановка сердца)
    private float fatigue = 0.0f;       // 0 -> 100 (на 100 обмороки)

    public float getPoutine() { return poutine; }
    public void setPoutine(float v) { this.poutine = clamp(v); }
    public void addPoutine(float v) { setPoutine(this.poutine + v); }

    public float getMapleSyrup() { return mapleSyrup; }
    public void setMapleSyrup(float v) { this.mapleSyrup = clamp(v); }
    public void addMapleSyrup(float v) { setMapleSyrup(this.mapleSyrup + v); }

    public float getAnxiety() { return anxiety; }
    public void setAnxiety(float v) { this.anxiety = clamp(v); }
    public void addAnxiety(float v) { setAnxiety(this.anxiety + v); }

    public float getFatigue() { return fatigue; }
    public void setFatigue(float v) { this.fatigue = clamp(v); }
    public void addFatigue(float v) { setFatigue(this.fatigue + v); }

    private float clamp(float val) {
        return Math.max(0.0f, Math.min(100.0f, val));
    }
}
