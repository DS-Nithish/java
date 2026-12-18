Here are ten defensive cybersecurity projects that look serious on a resume and in front of a HOD. I've avoided repeating the earlier ideas where I could, and each one has something concrete to show: a demo, benchmark, or open-source repo.

**1. Automated threat-hunting platform with a mini SIEM**  
Ingest logs from several sources (Linux auth logs, web server, Windows event logs) into Elasticsearch or OpenSearch, write detection rules mapped to MITRE ATT&CK, and add ML-based anomaly detection. Show an alert dashboard with a simulated attack replayed against it.  
_Resume line:_ "Built a SIEM with N ATT&CK-mapped detections and anomaly detection, tested against simulated attacks."

**2. Zero-trust access gateway**  
Build an identity-aware proxy that checks user identity, device posture, and context (time, location, risk score) on every request instead of trusting the network. Include MFA and short-lived tokens, and test it against session hijacking.  
_Why it impresses:_ zero trust is the dominant enterprise security model, and it shows architecture skill.

**3. Software supply chain security scanner**  
Detect malicious or typosquatted packages in npm and PyPI dependencies, check for known CVEs, generate an SBOM, and verify build provenance. Add a GitHub Action that blocks risky pull requests.  
_Why it impresses:_ supply chain attacks are among the biggest current industry concerns, and the output is a usable open-source tool.

**4. Honeypot network with attacker behavior analytics**  
Deploy honeypots (Cowrie, T-Pot) on a cloud VM, collect real attack traffic for several weeks, and analyze attacker techniques, origins, and credentials tried. Build a dashboard and publish findings.  
_Why it impresses:_ real-world data and original analysis, which is rare at student level and ideal for a paper or blog post.

**5. Explainable, adversarially robust malware classifier**  
Classify malware from static features (EMBER dataset) using ML, then test the model against evasion attacks and harden it with adversarial training. Add SHAP explanations. This project is about _detection and defense_, not writing malware.  
_Why it impresses:_ it combines ML, security, and adversarial robustness with measurable results.

**6. Secure code review bot using static analysis plus LLM**  
A GitHub bot that runs Semgrep or CodeQL on pull requests, uses an LLM to explain each finding and suggest a fix, and reduces false positives. Benchmark it on intentionally vulnerable apps like OWASP Juice Shop or DVWA.  
_Resume line:_ "Reduced false positives by X% and auto-suggested fixes for OWASP Top 10 issues."

**7. Passwordless authentication system with passkeys (WebAuthn/FIDO2)**  
Implement full WebAuthn registration and login, plus account recovery and a threat analysis against phishing and credential stuffing. Compare its security with password plus OTP.  
_Why it impresses:_ it shows applied cryptography and modern authentication, which every company cares about.

**8. Cloud security posture management tool**  
Scan an AWS or Azure account (a free-tier or sandbox environment) for misconfigurations such as public storage buckets, over-permissive IAM roles, and open ports. Produce a risk-scored report and auto-remediation suggestions as Terraform fixes.  
_Why it impresses:_ cloud security skills are in high demand, and the project maps directly to job descriptions.

**9. Digital forensics and incident response toolkit**  
Build a tool that takes a disk image or memory dump, extracts artifacts (browser history, logs, recent files), and builds an automated attack timeline with a visual report. Test it on public forensic challenge images.  
_Why it impresses:_ it's a niche, practical skill, and very few students attempt it.

**10. Privacy-preserving data sharing platform using differential privacy**  
Let multiple organizations share statistics (such as breach or fraud patterns) without exposing individual records, using differential privacy and secure aggregation. Report the privacy-versus-accuracy trade-off.  
_Why it impresses:_ it's research-grade privacy engineering with a clear mathematical story.

**How to get the most resume value from any of them**

- **Quantify results:** detection rate, false-positive rate, scan time, number of vulnerabilities found.
- **Open-source it** with a good README, architecture diagram, and demo GIF.
- **Write it up** as a short blog post or IEEE-style paper. That one extra step sets you apart.
- **Map it to recognized frameworks:** MITRE ATT&CK, OWASP Top 10, NIST CSF.
- **Get certified alongside:** Security+ or eJPT combined with one of these projects gives a strong profile.

**Suggested combination:** keep your post-quantum blockchain project as the main submission, and build one smaller project from this list on the side for your resume. **#3 (supply chain scanner)**, **#6 (secure code review bot)**, and **#8 (cloud posture tool)** are the ones that most directly match job postings, while **#4 (honeypot analytics)** is the quickest to get real, publishable data from.

If you tell me which one interests you, I can write a mini-plan like the one for your main project, or draft how to phrase it on your resume.