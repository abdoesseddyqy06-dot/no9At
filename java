async function searchNote() {
    const passInput = document.getElementById('studentPass').value;
    const examType = document.getElementById('examType').value; 
    const resultDiv = document.getElementById('result');
    
    // حط رابط SheetDB ديالك هنا
    const apiUrl = 'https://sheetdb.io/api/v1/w7sf0eugimmer'; 

    if (!passInput) {
        resultDiv.innerHTML = '<p class="error">المرجو إدخال كلمة السر!</p>';
        return;
    }

    resultDiv.innerHTML = 'جاري التحقق من البيانات...';

    try {
        // البحث باستعمال mot_passe
        const response = await fetch(`${apiUrl}/search?mot_passe=${passInput}`);
        const data = await response.json();

        if (data.length > 0) {
            const student = data[0];
            const selectedNote = student[examType]; 

            if (selectedNote !== undefined && selectedNote !== "") {
                resultDiv.innerHTML = `
                    <div class="success">
                        <span>نقطة ${document.getElementById('examType').selectedOptions[0].text} هي:</span>
                        <strong class="grade">${selectedNote} / 20</strong>
                    </div>`;
            } else {
                resultDiv.innerHTML = '<p class="error">نقطة هذا الفرض غير متوفرة حالياً.</p>';
            }
        } else {
            resultDiv.innerHTML = '<p class="error">كلمة السر غير صحيحة، حاول مرة أخرى!</p>';
        }
    } catch (error) {
        resultDiv.innerHTML = '<p class="error">حدث خطأ في الاتصال. تأكد من الإنترنت!</p>';
        console.error(error);
    }
}
