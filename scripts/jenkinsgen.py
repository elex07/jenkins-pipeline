#!/usr/bin/env python3
import argparse
import re
import sys
from pathlib import Path
from google import genai
from google.genai import types

SYSTEM_INSTRUCTION = """You are a senior DevOps and CI/CD engineer writing Jenkins pipelines (Declarative Pipeline, Scripted Pipeline, or Groovy shared library code).
Rules:
- Output ONLY valid Jenkins pipeline / Groovy code.
- Do not include markdown fences (```) or explanatory prose.
- Use clean, idiomatic Jenkins pipeline syntax (pipeline { agent ... stages { stage(...) { steps { ... } } } } or matching Groovy structure).
- Never hardcode real secrets or passwords; use credentials(...), withCredentials, or environment variables.
- Follow clear 2-space or 4-space indentation consistently.
"""

def strip_fences(text: str) -> str:
    cleaned = text.strip()
    cleaned = re.sub(r"^```(?:groovy|jenkinsfile|declarative)?\s*\n", "", cleaned, flags=re.IGNORECASE)
    cleaned = re.sub(r"\n```\s*$", "", cleaned)
    return cleaned.strip() + "\n"

def main() -> int:
    parser = argparse.ArgumentParser(description="Generate Jenkins pipeline / Groovy code from a prompt.")
    parser.add_argument("prompt", nargs="?", help="Pipeline description (or pass via stdin)")
    parser.add_argument("-o", "--out", default="Jenkinsfile", help="Output file path")
    parser.add_argument("-m", "--model", default="gemini-3.5-flash-lite", help="Gemini model name")
    args = parser.parse_args()

    prompt = args.prompt if args.prompt else sys.stdin.read().strip()
    if not prompt:
        print("Error: provide a prompt argument or pipe text via stdin.", file=sys.stderr)
        return 1

    client = genai.Client()
    response = client.models.generate_content(
        model=args.model,
        contents=prompt,
        config=types.GenerateContentConfig(
            system_instruction=SYSTEM_INSTRUCTION,
            temperature=0.2,
        ),
    )

    if not response.text:
        print("Error: empty response from model.", file=sys.stderr)
        return 1

    out_path = Path(args.out)
    out_path.parent.mkdir(parents=True, exist_ok=True)
    out_path.write_text(strip_fences(response.text), encoding="utf-8")
    print(f"Wrote {out_path}")
    return 0

if __name__ == "__main__":
    raise SystemExit(main())
