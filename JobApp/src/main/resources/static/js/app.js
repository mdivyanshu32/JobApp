// JobApp Frontend & AI Assistant JavaScript Module
document.addEventListener('DOMContentLoaded', () => {
  console.log('JobApp Modern Portal & AI Model Ready');

  // Client-side quick filter on viewalljobs page
  const searchInput = document.getElementById('clientSearchInput');
  if (searchInput) {
    searchInput.addEventListener('input', (e) => {
      const query = e.target.value.toLowerCase().trim();
      const jobCards = document.querySelectorAll('.job-card-col');
      
      jobCards.forEach(col => {
        const title = col.querySelector('.job-title')?.textContent.toLowerCase() || '';
        const desc = col.querySelector('.job-desc')?.textContent.toLowerCase() || '';
        const techBadges = Array.from(col.querySelectorAll('.tech-badge')).map(b => b.textContent.toLowerCase()).join(' ');

        if (title.includes(query) || desc.includes(query) || techBadges.includes(query)) {
          col.style.display = 'block';
        } else {
          col.style.display = 'none';
        }
      });
    });
  }

  // Filter by clicking on tech badge
  const techBadges = document.querySelectorAll('.filterable-tech');
  techBadges.forEach(badge => {
    badge.addEventListener('click', () => {
      const techName = badge.dataset.tech || badge.textContent.trim();
      if (searchInput) {
        searchInput.value = techName;
        searchInput.dispatchEvent(new Event('input'));
      } else {
        window.location.href = `/viewalljobs?keyword=${encodeURIComponent(techName)}`;
      }
    });
  });
});

// Toast notification helper
function showToast(message, type = 'success') {
  const toastContainer = document.getElementById('toastContainer');
  if (!toastContainer) return;

  const toastEl = document.createElement('div');
  toastEl.className = `alert alert-${type === 'success' ? 'success' : 'danger'} alert-dismissible fade show text-white border-0 shadow-lg`;
  toastEl.style.background = type === 'success' ? 'linear-gradient(135deg, #10b981 0%, #059669 100%)' : 'linear-gradient(135deg, #f43f5e 0%, #e11d48 100%)';
  toastEl.innerHTML = `
    <strong>${message}</strong>
    <button type="button" class="btn-close btn-close-white" data-bs-dismiss="alert" aria-label="Close"></button>
  `;

  toastContainer.appendChild(toastEl);
  setTimeout(() => {
    toastEl.classList.remove('show');
    setTimeout(() => toastEl.remove(), 300);
  }, 4000);
}

// Copy job detail link
function copyJobLink(jobId) {
  const url = `${window.location.origin}/job/${jobId}`;
  navigator.clipboard.writeText(url).then(() => {
    showToast('Job link copied to clipboard!', 'success');
  }).catch(() => {
    showToast('Failed to copy link', 'danger');
  });
}

// 🤖 AI RESUME MATCHER FUNCTION
async function runAiResumeMatch() {
  const jobIdEl = document.getElementById('jobPostId');
  const resumeInputEl = document.getElementById('aiResumeInput');
  const matchResultEl = document.getElementById('aiMatchResult');
  const btnMatch = document.getElementById('btnRunAiMatch');

  if (!jobIdEl || !resumeInputEl || !matchResultEl) return;
  const resumeText = resumeInputEl.value.trim();

  if (!resumeText) {
    showToast('Please paste your resume text to analyze match.', 'danger');
    return;
  }

  btnMatch.disabled = true;
  btnMatch.innerHTML = '<span class="spinner-border spinner-border-sm me-2"></span> Analyzing with AI...';

  try {
    const response = await fetch('/api/ai/match', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({
        jobId: parseInt(jobIdEl.textContent.trim()),
        resumeText: resumeText
      })
    });

    if (!response.ok) throw new Error('AI Service error');
    const data = await response.json();

    matchResultEl.classList.remove('d-none');
    
    // Animate progress bar & score badge
    const score = data.matchScore || 0;
    const scoreBadge = document.getElementById('aiScoreBadge');
    const progressBar = document.getElementById('aiProgressBar');

    scoreBadge.textContent = `${score}% Match`;
    progressBar.style.width = `${score}%`;
    progressBar.className = `progress-bar progress-bar-striped progress-bar-animated ${score >= 75 ? 'bg-success' : score >= 50 ? 'bg-warning' : 'bg-danger'}`;

    // Render Matching Skills
    const matchingDiv = document.getElementById('aiMatchingSkills');
    matchingDiv.innerHTML = (data.matchingSkills && data.matchingSkills.length > 0)
      ? data.matchingSkills.map(s => `<span class="badge bg-success me-1 mb-1 px-2 py-1"><i class="bi bi-check-circle-fill me-1"></i>${s}</span>`).join('')
      : '<span class="text-muted small">None detected</span>';

    // Render Missing Skills
    const missingDiv = document.getElementById('aiMissingSkills');
    missingDiv.innerHTML = (data.missingSkills && data.missingSkills.length > 0)
      ? data.missingSkills.map(s => `<span class="badge bg-danger me-1 mb-1 px-2 py-1"><i class="bi bi-x-circle-fill me-1"></i>${s}</span>`).join('')
      : '<span class="text-muted small">All required skills matched! 🎉</span>';

    // Render Advice
    document.getElementById('aiAdviceText').textContent = data.advice || '';
    showToast('AI Resume Analysis Complete!', 'success');

  } catch (err) {
    showToast('Error analyzing resume with AI.', 'danger');
  } finally {
    btnMatch.disabled = false;
    btnMatch.innerHTML = '<i class="bi bi-lightning-charge-fill me-1"></i> Analyze Match with AI';
  }
}

// ✨ AI JOB DESCRIPTION GENERATOR FUNCTION
async function generateAiDescription() {
  const profileEl = document.getElementById('postProfileInput');
  const expEl = document.getElementById('reqExpInput');
  const techSelectEl = document.getElementById('postTechSelect');
  const descInputEl = document.getElementById('postDescInput');

  if (!profileEl || !descInputEl) return;
  const profile = profileEl.value.trim();
  if (!profile) {
    showToast('Please enter a Job Title first!', 'danger');
    profileEl.focus();
    return;
  }

  const selectedTechs = techSelectEl ? Array.from(techSelectEl.selectedOptions).map(opt => opt.value) : [];
  const experience = expEl ? parseInt(expEl.value) || 2 : 2;

  try {
    showToast('AI is generating job description...', 'success');
    const response = await fetch('/api/ai/generate-desc', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({
        postProfile: profile,
        reqExperience: experience,
        postTechStack: selectedTechs
      })
    });

    if (!response.ok) throw new Error('Failed to generate description');
    const data = await response.json();
    if (data.generatedDescription) {
      descInputEl.value = data.generatedDescription;
      showToast('AI Description Generated!', 'success');
    }
  } catch (err) {
    showToast('Error generating AI description', 'danger');
  }
}

// 🧠 AI INTERVIEW QUESTIONS GENERATOR FUNCTION
async function loadAiInterviewQuestions() {
  const jobIdEl = document.getElementById('jobPostId');
  const container = document.getElementById('aiQuestionsContainer');
  if (!jobIdEl || !container) return;

  container.innerHTML = '<div class="text-center py-3"><span class="spinner-border spinner-border-sm text-info me-2"></span> Generating AI Interview Questions...</div>';

  try {
    const jobId = parseInt(jobIdEl.textContent.trim());
    const response = await fetch(`/api/ai/interview-questions/${jobId}`);
    if (!response.ok) throw new Error('Q&A Error');
    const questions = await response.json();

    if (!questions || questions.length === 0) {
      container.innerHTML = '<p class="text-muted small">No questions available.</p>';
      return;
    }

    let html = '<div class="accordion" id="aiQAAccordion">';
    questions.forEach((q, idx) => {
      html += `
        <div class="accordion-item text-white border-secondary mb-2" style="background: rgba(15, 23, 42, 0.7); border-radius: 0.75rem; overflow: hidden;">
          <h2 class="accordion-header" id="heading${idx}">
            <button class="accordion-button collapsed text-white" type="button" data-bs-toggle="collapse" data-bs-target="#collapse${idx}" style="background: rgba(30, 41, 59, 0.8);">
              <span class="badge bg-purple me-2" style="background: #a855f7;">${q.tech || 'Tech'}</span> ${q.question}
            </button>
          </h2>
          <div id="collapse${idx}" class="accordion-collapse collapse" data-bs-parent="#aiQAAccordion">
            <div class="accordion-body text-slate-300 small" style="color: #cbd5e1;">
              <strong>💡 Model Answer Focus / Key Points:</strong><br>${q.hint}
            </div>
          </div>
        </div>
      `;
    });
    html += '</div>';

    container.innerHTML = html;
    showToast('AI Interview Questions Loaded!', 'success');
  } catch (err) {
    container.innerHTML = '<p class="text-danger small">Failed to load AI questions.</p>';
  }
}
