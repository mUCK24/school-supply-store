import { useState } from "react";
import { useNavigate } from "react-router-dom";
import { login, register, setSession } from "../api";

export function Login(){
    let navigate = useNavigate();
    let [mode, setMode] = useState("login");
    let [form, setForm] = useState({ fullName: "", email: "", password: "", phone: "" });
    let [error, setError] = useState("");
    let [busy, setBusy] = useState(false);

    function change(e){
        setForm({ ...form, [e.target.name]: e.target.value });
    }

    async function submit(e){
        e.preventDefault();
        setError("");
        setBusy(true);
        try{
            if(mode === "register"){
                // POST /api/v1/auth/register
                await register({
                    fullName: form.fullName,
                    email: form.email,
                    password: form.password,
                    phone: form.phone || null,
                });
            }
            // POST /api/v1/auth/login -> { userId, role }
            let res = await login(form.email, form.password);
            setSession({ userId: res.userId, role: res.role, email: form.email });
            navigate("/Shop");
        }catch(err){
            setError(err.message);
        }finally{
            setBusy(false);
        }
    }

    return(
        <section className="login-page">
            <form className="login-card" onSubmit={submit}>
                <div className="btn-group w-100 mb-3">
                    <button type="button" className={"btn " + (mode === "login" ? "btn-success" : "btn-outline-success")}
                        onClick={() => { setMode("login"); setError(""); }}>Log in</button>
                    <button type="button" className={"btn " + (mode === "register" ? "btn-success" : "btn-outline-success")}
                        onClick={() => { setMode("register"); setError(""); }}>Register</button>
                </div>
                {mode === "register" && (
                    <div className="mb-3">
                        <label className="form-label" htmlFor="fullName">Full name</label>
                        <input className="form-control" id="fullName" name="fullName" value={form.fullName} onChange={change} required />
                    </div>
                )}
                <div className="mb-3">
                    <label className="form-label" htmlFor="email">Email</label>
                    <input className="form-control" id="email" name="email" type="email" value={form.email} onChange={change} required />
                </div>
                <div className="mb-3">
                    <label className="form-label" htmlFor="password">Password</label>
                    <input className="form-control" id="password" name="password" type="password" value={form.password} onChange={change} required />
                </div>
                {mode === "register" && (
                    <div className="mb-3">
                        <label className="form-label" htmlFor="phone">Phone (optional)</label>
                        <input className="form-control" id="phone" name="phone" placeholder="01xxxxxxxxx" value={form.phone} onChange={change} />
                    </div>
                )}
                {error && <div className="alert alert-danger py-2">{error}</div>}
                <button type="submit" className="btn btn-success w-100" disabled={busy}>
                    {busy ? "Please wait..." : mode === "login" ? "Log in" : "Create account"}
                </button>
            </form>
        </section>
    );
}
